package uz.mimsoft.menu.service.order.api.v1;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.util.PageUtil;
import uz.mimsoft.menu.service.common.util.order.OrderResponse;
import uz.mimsoft.menu.service.common.util.order.OrderStatus;
import uz.mimsoft.menu.service.common.util.order.PaymentType;
import uz.mimsoft.menu.service.common.util.order.PreparationType;
import uz.mimsoft.menu.service.common.util.user.UserPrincipal;
import uz.mimsoft.menu.service.order.model.request.OrderRequest;
import uz.mimsoft.menu.service.order.service.OrderService;

@RestController
@RequestMapping("api/order/v1/order")
@RequiredArgsConstructor
public class OrderController {

  private final OrderService orderService;

  @GetMapping("/user/{userId}")
  public Mono<Page<OrderResponse>> getAllOrderByUserId(
      @PathVariable("userId") UUID userId,
      @RequestParam(required = false) OrderStatus status, // todo ?
      @RequestParam(required = false) PaymentType paymentType, // todo ?
      @RequestParam(required = false) PreparationType preparationType, // todo ?
      @RequestParam(value = "page", required = false, defaultValue = "0") Integer page,
      @RequestParam(value = "size", required = false, defaultValue = "10") Integer size,
      @RequestParam(value = "sort", required = false) String sort,
      @AuthenticationPrincipal UserPrincipal userPrincipal) {
    return orderService.findAllOrderByUserId(
        userId,
        status,
        paymentType,
        preparationType,
        PageUtil.getPageable(page, size, sort),
        userPrincipal);
  }

  @GetMapping("/{id}")
  public Mono<OrderResponse> getOrderById(
      @PathVariable("id") UUID id, @AuthenticationPrincipal UserPrincipal userPrincipal) {
    return orderService.findOrderById(id, userPrincipal);
  }

  @PostMapping
  public Mono<OrderResponse> creatMerchant(@RequestBody OrderRequest request) {
    return orderService.createOrder(request);
  }

  @PostMapping("/cancel/{id}")
  public Mono<Void> cancelOrder(@PathVariable UUID id) {
    return orderService.cancelOrder(id);
  }
}
