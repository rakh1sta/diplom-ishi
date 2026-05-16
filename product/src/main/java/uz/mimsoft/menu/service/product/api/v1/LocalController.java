package uz.mimsoft.menu.service.product.api.v1;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import uz.mimsoft.menu.service.common.util.product.ProductResponse;
import uz.mimsoft.menu.service.product.service.ProductService;

@Log4j2
@RestController
@RequestMapping("/api/product/v1/local")
@RequiredArgsConstructor
public class LocalController {
  private final ProductService productService;

  // for OrderResponse
  @PostMapping("/product/in-list")
  public Flux<ProductResponse> getAllInList(@RequestBody List<UUID> uuids) {
    return productService.getAllProductInList(uuids);
  }
}
