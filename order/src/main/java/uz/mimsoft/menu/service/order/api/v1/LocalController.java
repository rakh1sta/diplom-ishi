package uz.mimsoft.menu.service.order.api.v1;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.util.order.OrderStatus;
import uz.mimsoft.menu.service.common.util.reply.OrderOperationReply;
import uz.mimsoft.menu.service.order.service.OrderService;

@RestController
@RequestMapping("api/order/v1/local")
@RequiredArgsConstructor
public class LocalController {

  private final OrderService orderService;

  // used for only bot
  @GetMapping("/order/merchant/{branchId}")
  public Flux<OrderOperationReply> getAllOrder(
      @PathVariable("branchId") UUID branchId, @RequestParam UUID merchantId) {
    return orderService.findRequestedOrders(merchantId, branchId);
  }

  // used for only bot
  @PostMapping("/order/change/status/{orderId}")
  public Mono<OrderOperationReply> changeOrderStatus(
      @PathVariable("orderId") UUID orderId, @RequestParam OrderStatus status) {
    return orderService.changeStatus(orderId, status);
  }
}
