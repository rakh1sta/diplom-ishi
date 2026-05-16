package uz.mimsoft.menu.service.order.service;

import java.util.*;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.exception.NotFoundException;
import uz.mimsoft.menu.service.common.exception.handler.ErrorCode;
import uz.mimsoft.menu.service.order.model.mapper.ProductMapper;
import uz.mimsoft.menu.service.order.model.request.ProductItemRequest;
import uz.mimsoft.menu.service.order.model.response.ProductItemResponse;
import uz.mimsoft.menu.service.order.repository.ProductRepository;

@Service
@Log4j2
@RequiredArgsConstructor
public class ProductService {

  private final ProductRepository productRepository;

  public Flux<ProductItemResponse> saveProduct(UUID orderId, List<ProductItemRequest> request) {
    log.debug("save order products {}", request);
    return Flux.fromIterable(request)
        .map(request1 -> ProductMapper.INSTANCE.toEntity(orderId, request1))
        .collectList()
        .flatMapMany(productRepository::saveAll)
        .map(ProductMapper.INSTANCE::toResponse);
  }

  public Flux<ProductItemResponse> findAllProductByOrder(UUID orderId) {
    System.out.println(orderId);
    return productRepository
        .findAllByOrderIdAndDeletedFalse(orderId)
        .switchIfEmpty(Mono.error(new NotFoundException(ErrorCode.PRODUCT_NOT_FOUND)))
        .map(ProductMapper.INSTANCE::toResponse);
  }

  public Mono<Map<UUID, List<ProductItemResponse>>> findAllProduct(List<UUID> orderUUIDs) {
    return productRepository
        .findAllProductByOrderIdInAndDeletedFalse(orderUUIDs)
        .switchIfEmpty(Flux.empty())
        .map(ProductMapper.INSTANCE::toResponse)
        .collect(Collectors.groupingBy(ProductItemResponse::orderId));
  }
}
