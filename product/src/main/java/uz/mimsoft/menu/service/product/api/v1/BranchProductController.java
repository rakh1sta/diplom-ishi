package uz.mimsoft.menu.service.product.api.v1;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.util.product.ProductResponse;
import uz.mimsoft.menu.service.common.util.restaurant.BranchResponse;
import uz.mimsoft.menu.service.product.service.BranchProductService;

@Log4j2
@RestController
@RequestMapping("/api/product/v1")
@RequiredArgsConstructor
public class BranchProductController {
  private final BranchProductService service;

  @GetMapping("/branch/{branchId}/product")
  public Flux<ProductResponse> getAllByBranch(
      @PathVariable("branchId") UUID branchId, @RequestParam UUID merchantId) {
    return service.getAllByBranch(merchantId, branchId);
  }

  @GetMapping("/product/{productId}/branch")
  public Flux<BranchResponse> getAllByProduct(
      @PathVariable("productId") UUID productId, @RequestParam UUID merchantId) {
    return service.getAllByProduct(merchantId, productId);
  }

  @PostMapping
  public Mono<Void> createProduct(
      @RequestParam UUID merchantId, @RequestParam UUID productId, @RequestParam UUID branchId) {
    return service.createBranchProduct(merchantId, branchId, productId);
  }

  @DeleteMapping("/product/{productId}/branch/{branchId}")
  public Mono<Void> deleteProduct(
      @RequestParam UUID merchantId,
      @PathVariable("productId") UUID productId,
      @PathVariable("branchId") UUID branchId) {
    return service.deleteBranchProduct(merchantId, branchId, productId);
  }
}
