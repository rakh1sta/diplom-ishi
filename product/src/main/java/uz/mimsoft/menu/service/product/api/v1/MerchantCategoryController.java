package uz.mimsoft.menu.service.product.api.v1;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.util.PageUtil;
import uz.mimsoft.menu.service.product.model.request.MerchantCategoryModel;
import uz.mimsoft.menu.service.product.service.MerchantCategoryService;

@Log4j2
@RestController
@RequestMapping("/api/product/v1/merchant/category")
@RequiredArgsConstructor
public class MerchantCategoryController {
  private final MerchantCategoryService service;

  @GetMapping("/{merchantId}")
  public Mono<Page<MerchantCategoryModel>> getAll(
      @PathVariable UUID merchantId,
      @RequestParam(required = false) String search,
      @RequestParam(value = "page", required = false, defaultValue = "0") Integer page,
      @RequestParam(value = "size", required = false, defaultValue = "10") Integer size,
      @RequestParam(value = "sort", required = false) String sort) {
    return service.getAllCategory(merchantId, search, PageUtil.getPageable(page, size, sort));
  }

  @PostMapping
  public Mono<MerchantCategoryModel> createCategory(@RequestBody MerchantCategoryModel request) {
    return service.createCategory(request);
  }

  @DeleteMapping("/{id}")
  public Mono<Void> deleteCategory(@PathVariable("id") UUID id) {
    return service.deleteCategory(id);
  }
}
