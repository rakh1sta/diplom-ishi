package uz.mimsoft.menu.service.order.service;

import java.util.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.exception.InvalidArgumentException;
import uz.mimsoft.menu.service.common.exception.InvalidOperationException;
import uz.mimsoft.menu.service.common.exception.NotFoundException;
import uz.mimsoft.menu.service.common.exception.handler.ErrorCode;
import uz.mimsoft.menu.service.common.util.method.Util;
import uz.mimsoft.menu.service.common.util.order.*;
import uz.mimsoft.menu.service.common.util.reply.OrderOperationReply;
import uz.mimsoft.menu.service.common.util.restaurant.BranchResponse;
import uz.mimsoft.menu.service.common.util.restaurant.MerchantResponse;
import uz.mimsoft.menu.service.common.util.user.UserPrincipal;
import uz.mimsoft.menu.service.jms.JmsPublisher;
import uz.mimsoft.menu.service.order.domain.OrderEntity;
import uz.mimsoft.menu.service.order.feign.RestaurantServiceClient;
import uz.mimsoft.menu.service.order.model.mapper.OrderMapper;
import uz.mimsoft.menu.service.order.model.request.OrderRequest;
import uz.mimsoft.menu.service.order.repository.CustomRepository;
import uz.mimsoft.menu.service.order.repository.OrderRepository;
import uz.mimsoft.menu.service.order.util.Utils;

@Service
@Log4j2
@RequiredArgsConstructor
public class OrderService {

  private final OrderRepository orderRepository;
  private final RestaurantServiceClient restaurantServiceClient;
  private final CustomRepository customRepository;
  private final ProductService productService;
  private final JmsPublisher jmsPublisher;
  private final OrderNumberService orderNumberService;

  public Mono<OrderResponse> createOrder(OrderRequest request) {
    log.debug("Create order {}", request.id());
    return Flux.fromIterable(request.products())
        .map(p -> p.price() * p.count())
        .reduce(0.0, Double::sum)
        .flatMap(
            expectedTotal -> {
              if (!Objects.equals(expectedTotal, request.totalPrice())) {
                return Mono.error(
                    new InvalidArgumentException(ErrorCode.ORDER_TOTAL_PRICE_MISMATCH));
              }
              return orderNumberService
                  .generateNumber(request.merchant().id())
                  .flatMap(
                      number ->
                          orderRepository.save(OrderMapper.INSTANCE.toEntity(request, number)))
                  .flatMap(
                      order ->
                          productService
                              .saveProduct(order.getId(), request.products())
                              .collectList()
                              .map(
                                  products ->
                                      OrderMapper.INSTANCE.toResponse(
                                          order,
                                          request.user(),
                                          request.merchant(),
                                          request.branch(),
                                          products))
                              .flatMap(
                                  response -> {
                                    String uz = Utils.generateMessage(response, Language.UZ);
                                    String en = Utils.generateMessage(response, Language.EN);
                                    String ru = Utils.generateMessage(response, Language.RU);
                                    order.setTelegramMessageUz(uz);
                                    order.setTelegramMessageEn(en);
                                    order.setTelegramMessageRu(ru);

                                    return orderRepository
                                        .save(order)
                                        .then(
                                            jmsPublisher.publish(
                                                OrderMapper.INSTANCE.toResponse(order)))
                                        .thenReturn(response);
                                  }));
            });
  }

  public Mono<Void> cancelOrder(UUID orderId) {
    log.debug("cancel order with id " + orderId);
    return orderRepository
        .findByIdAndDeletedFalse(orderId)
        .flatMap(
            order -> {
              if (OrderStatus.REQUESTED
                  != order.getOrderStatus()) { // todo not showing main message
                return Mono.error(new InvalidOperationException(ErrorCode.CAN_NOT_CANCEL.name));
              }
              order.setOrderStatus(OrderStatus.CANCELLED);
              return orderRepository.save(order);
            })
        .flatMap(item -> jmsPublisher.publish(OrderMapper.INSTANCE.toResponse(item)));
  }

  public Mono<OrderResponse> findOrderById(UUID id, UserPrincipal userPrincipal) {
    log.debug("find order with id " + id);
    return orderRepository
        .findById(id)
        .switchIfEmpty(Mono.error(new NotFoundException(ErrorCode.ORDER_NOT_FOUND)))
        .flatMap(
            orderEntity ->
                Mono.zip(
                        restaurantServiceClient.findMerchantById(orderEntity.getMerchantId()),
                        restaurantServiceClient.findBranchById(orderEntity.getBranchId()),
                        productService.findAllProductByOrder(id).collectList())
                    .map(
                        tuple ->
                            OrderMapper.INSTANCE.toResponse(
                                orderEntity,
                                userPrincipal.user(),
                                tuple.getT1(),
                                tuple.getT2(),
                                tuple.getT3())));
  }

  public Mono<Page<OrderResponse>> findAllOrderByUserId(
      UUID userId,
      OrderStatus status,
      PaymentType paymentType,
      PreparationType preparationType,
      Pageable pageable,
      UserPrincipal userPrincipal) {

    log.debug("find orders by userId " + userId);
    return customRepository
        .findAllOrderByUserId(userId, status, paymentType, preparationType, pageable)
        .collectList()
        .zipWith(
            customRepository.findAllOrderByUserIdCount(
                userId, status, paymentType, preparationType))
        .flatMap(
            tuple -> {
              List<OrderEntity> data = tuple.getT1();
              List<UUID> merchantUUIDs = Util.idList(data, OrderEntity::getMerchantId);
              List<UUID> branchUUIDs = Util.idList(data, OrderEntity::getBranchId);
              List<UUID> orderUUIDs = Util.idList(data, OrderEntity::getId);

              return Mono.zip(
                      restaurantServiceClient.findAllMerchantInList(merchantUUIDs).collectList(),
                      restaurantServiceClient.findAllBranchInList(branchUUIDs).collectList(),
                      productService.findAllProduct(orderUUIDs))
                  .map(
                      item -> {
                        Map<UUID, MerchantResponse> merchantMap =
                            Util.mapById(item.getT1(), MerchantResponse::id);
                        Map<UUID, BranchResponse> branchMap =
                            Util.mapById(item.getT2(), BranchResponse::id);

                        List<OrderResponse> list =
                            data.stream()
                                .map(
                                    order ->
                                        OrderMapper.INSTANCE.toResponse(
                                            order,
                                            userPrincipal.user(),
                                            merchantMap.get(order.getMerchantId()),
                                            branchMap.get(order.getBranchId()),
                                            item.getT3().get(order.getId())))
                                .toList();

                        return new PageImpl<>(list, pageable, tuple.getT2());
                      });
            });
  }

  // bot
  public Flux<OrderOperationReply> findRequestedOrders(UUID merchantId, UUID branchId) {
    log.debug(
        "find in progress orders by merchantId {} and branchId {} for bot", merchantId, branchId);
    return orderRepository
        .findAllByMerchantIdAndBranchIdAndDeletedFalse(merchantId, branchId)
        .filter(
            order ->
                List.of(
                        OrderStatus.REQUESTED,
                        OrderStatus.CONFIRMED,
                        OrderStatus.READY,
                        OrderStatus.PREPARING)
                    .contains(order.getOrderStatus()))
        .map(OrderMapper.INSTANCE::toResponse);
  }

  public Mono<OrderOperationReply> changeStatus(UUID orderId, OrderStatus orderStatus) {
    return orderRepository
        .findByIdAndDeletedFalse(orderId)
        .flatMap(
            order -> {
              order.setOrderStatus(orderStatus);
              return orderRepository.save(order);
            })
        .map(OrderMapper.INSTANCE::toResponse);
  }
}
