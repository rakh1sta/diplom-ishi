package uz.mimsoft.menu.service.product.api.v1;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.util.PageUtil;
import uz.mimsoft.menu.service.common.util.product.ProductResponse;
import uz.mimsoft.menu.service.product.model.request.ProductRequest;
import uz.mimsoft.menu.service.product.service.ProductService;

@Log4j2
@RestController
@RequestMapping("/api/product/v1/product")
@RequiredArgsConstructor
public class ProductController {
  private final ProductService service;

  @GetMapping("/merchant/{merchantId}")
  public Mono<Page<ProductResponse>> getAll(
      @PathVariable UUID merchantId,
      @RequestParam(required = false) String search,
      @RequestParam(required = false) List<UUID> branchId,
      @RequestParam(required = false) List<UUID> foodCategoryId,
      @RequestParam(required = false) List<UUID> merchantCategoryId,
      @RequestParam(value = "page", required = false, defaultValue = "0") Integer page,
      @RequestParam(value = "size", required = false, defaultValue = "10") Integer size,
      @RequestParam(value = "sort", required = false) String sort) {
    return service.getAllProduct(
        merchantId,
        search,
        foodCategoryId,
        branchId,
        merchantCategoryId,
        PageUtil.getPageable(page, size, sort));
  }

  @GetMapping("/{id}")
  public Mono<ProductResponse> getById(
      @PathVariable UUID id, @RequestParam(required = false) UUID merchantId) {
    return service.getById(merchantId, id);
  }

  @PostMapping
  public Mono<ProductResponse> createProduct(@RequestBody ProductRequest request) {
    return service.createProduct(request);
  }

  @PutMapping("/{id}")
  public Mono<ProductResponse> updateProduct(
      @PathVariable("id") UUID id, @RequestBody ProductRequest request) {
    return service.updateProduct(id, request);
  }

  @DeleteMapping("/{id}")
  public Mono<Void> deleteProduct(@PathVariable("id") UUID id, @RequestParam UUID merchantId) {
    return service.deleteProduct(merchantId, id);
  }
}
