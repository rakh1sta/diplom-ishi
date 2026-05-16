package uz.mimsoft.menu.service.product.api.v1;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.util.PageUtil;
import uz.mimsoft.menu.service.product.model.request.CategoryRequest;
import uz.mimsoft.menu.service.product.model.response.CategoryResponse;
import uz.mimsoft.menu.service.product.service.CategoryService;

@Log4j2
@RestController
@RequestMapping("/api/product/v1/category")
@RequiredArgsConstructor
public class CategoryController {
  private final CategoryService categoryService;

  @GetMapping
  public Mono<Page<CategoryResponse>> getAll(
      @RequestParam(required = false) String search,
      @RequestParam(required = false) List<UUID> countryIds,
      @RequestParam(value = "page", required = false, defaultValue = "0") Integer page,
      @RequestParam(value = "size", required = false, defaultValue = "10") Integer size,
      @RequestParam(value = "sort", required = false) String sort) {
    return categoryService.getAllCategory(
        search, countryIds, PageUtil.getPageable(page, size, sort));
  }

  @PostMapping
  public Mono<CategoryResponse> createCategory(@RequestBody CategoryRequest request) {
    return categoryService.createCategory(request);
  }

  @DeleteMapping("/{id}")
  public Mono<Void> deleteCategory(@PathVariable("id") UUID id) {
    return categoryService.deleteCategory(id);
  }
}
