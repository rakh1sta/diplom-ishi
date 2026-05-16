package uz.mimsoft.menu.service.product.repository;

import java.util.*;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.util.PageUtil;
import uz.mimsoft.menu.service.product.domain.CategoryEntity;
import uz.mimsoft.menu.service.product.domain.MerchantCategoryEntity;
import uz.mimsoft.menu.service.product.domain.ProductEntity;
import uz.mimsoft.menu.service.product.util.Constants;

@Repository
@RequiredArgsConstructor
public class CustomRepository {
  private final DatabaseClient databaseClient;

  public Flux<ProductEntity> findAllProduct(
      UUID merchantId,
      String search,
      List<UUID> categoryIds,
      List<UUID> branchIds,
      List<UUID> merchantCategoryIds,
      Pageable pageable) {
    HashMap<String, Object> params = new HashMap<>();
    StringBuilder query = new StringBuilder();
    query
        .append("SELECT * FROM ")
        .append(Constants.SCHEMA)
        .append(".")
        .append(Constants.TABLE_PRODUCT);
    query.append(" WHERE deleted = false");

    if (merchantId != null) {
      query.append(" AND merchant_id = :merchantId");
      params.put("merchantId", merchantId);
    }

    if (search != null && !search.isBlank()) {
      query.append(" AND (name_uz ILIKE :search OR name_ru ILIKE :search OR name_en ILIKE :search)");
      params.put("search", "%" + search + "%");
    }

    if (categoryIds != null && !categoryIds.isEmpty()) {
      query.append(" AND category_id IN (:categoryIds)");
      params.put("categoryIds", categoryIds);
    }

    if (merchantCategoryIds != null && !merchantCategoryIds.isEmpty()) {
      query.append(" AND merchant_category_id IN (:merchantCategoryIds)");
      params.put("merchantCategoryIds", merchantCategoryIds);
    }

    if (branchIds != null && !branchIds.isEmpty()) {
      query
          .append(" AND id IN (SELECT product_id FROM ")
          .append(Constants.SCHEMA)
          .append(".")
          .append(Constants.TABLE_BRANCH_PRODUCT)
          .append(" WHERE branch_id IN (:branchIds) AND deleted = false)");
      params.put("branchIds", branchIds);
    }

    if (pageable != null) {
      if (pageable.getSort().isSorted()) {
        query.append(" ORDER BY ");
        String sorting =
            pageable.getSort().stream()
                .map(order -> order.getProperty() + " " + (order.isAscending() ? "asc" : "desc"))
                .collect(Collectors.joining(", "));
        query.append(PageUtil.toSnakeCase(sorting));
      }
      query
          .append(" LIMIT ")
          .append(pageable.getPageSize())
          .append(" OFFSET ")
          .append(pageable.getOffset());
    }

    var spec = this.databaseClient.sql(query.toString());
    for (Map.Entry<String, Object> entry : params.entrySet()) {
      spec = spec.bind(entry.getKey(), entry.getValue());
    }
    return spec.map(RowMappers.PRODUCT_MAPPING_FUNCTION).all();
  }

  public Mono<Long> findAllProductCount(
      UUID merchantId,
      String search,
      List<UUID> categoryIds,
      List<UUID> branchIds,
      List<UUID> merchantCategoryIds) {
    HashMap<String, Object> params = new HashMap<>();
    StringBuilder query = new StringBuilder();
    query
        .append("SELECT count(*) FROM ")
        .append(Constants.SCHEMA)
        .append(".")
        .append(Constants.TABLE_PRODUCT);
    query.append(" WHERE deleted = false");

    if (merchantId != null) {
      query.append(" AND merchant_id = :merchantId");
      params.put("merchantId", merchantId);
    }

    if (search != null && !search.isBlank()) {
      query.append(" AND (name_uz ILIKE :search OR name_ru ILIKE :search OR name_en ILIKE :search)");
      params.put("search", "%" + search + "%");
    }

    if (categoryIds != null && !categoryIds.isEmpty()) {
      query.append(" AND category_id IN (:categoryIds)");
      params.put("categoryIds", categoryIds);
    }

    if (merchantCategoryIds != null && !merchantCategoryIds.isEmpty()) {
      query.append(" AND merchant_category_id IN (:merchantCategoryIds)");
      params.put("merchantCategoryIds", merchantCategoryIds);
    }

    if (branchIds != null && !branchIds.isEmpty()) {
      query
          .append(" AND id IN (SELECT product_id FROM ")
          .append(Constants.SCHEMA)
          .append(".")
          .append(Constants.TABLE_BRANCH_PRODUCT)
          .append(" WHERE branch_id IN (:branchIds) AND deleted = false)");
      params.put("branchIds", branchIds);
    }

    var spec = this.databaseClient.sql(query.toString());
    for (Map.Entry<String, Object> entry : params.entrySet()) {
      spec = spec.bind(entry.getKey(), entry.getValue());
    }
    return spec.map(row -> row.get(0, Long.class)).one();
  }

  public Flux<CategoryEntity> findAllCategory(
      String search, List<UUID> countryIds, Pageable pageable) {
    HashMap<String, Object> params = new HashMap<>();
    StringBuilder query = new StringBuilder();
    query
        .append("SELECT * FROM ")
        .append(Constants.SCHEMA)
        .append(".")
        .append(Constants.TABLE_CATEGORY);
    query.append(" WHERE deleted = false");

    if (search != null && !search.isBlank()) {
      query.append(" AND (name_uz ILIKE :search OR name_ru ILIKE :search OR name_en ILIKE :search)");
      params.put("search", "%" + search + "%");
    }

    if (countryIds != null && !countryIds.isEmpty()) {
      query.append(" AND country_id IN (:countryIds)");
      params.put("countryIds", countryIds);
    }

    if (pageable != null) {
      if (pageable.getSort().isSorted()) {
        query.append(" ORDER BY ");
        String sorting =
            pageable.getSort().stream()
                .map(order -> order.getProperty() + " " + (order.isAscending() ? "asc" : "desc"))
                .collect(Collectors.joining(", "));
        query.append(PageUtil.toSnakeCase(sorting));
      }
      query
          .append(" LIMIT ")
          .append(pageable.getPageSize())
          .append(" OFFSET ")
          .append(pageable.getOffset());
    }

    var spec = this.databaseClient.sql(query.toString());
    for (Map.Entry<String, Object> entry : params.entrySet()) {
      spec = spec.bind(entry.getKey(), entry.getValue());
    }
    return spec.map(RowMappers.CATEGORY_MAPPING_FUNCTION).all();
  }

  public Mono<Long> findAllCategoryCount(String search, List<UUID> countryIds) {
    HashMap<String, Object> params = new HashMap<>();
    StringBuilder query = new StringBuilder();
    query
        .append("SELECT count(*) FROM ")
        .append(Constants.SCHEMA)
        .append(".")
        .append(Constants.TABLE_CATEGORY);
    query.append(" WHERE deleted = false");

    if (search != null && !search.isBlank()) {
      query.append(" AND (name_uz ILIKE :search OR name_ru ILIKE :search OR name_en ILIKE :search)");
      params.put("search", "%" + search + "%");
    }

    if (countryIds != null && !countryIds.isEmpty()) {
      query.append(" AND country_id IN (:countryIds)");
      params.put("countryIds", countryIds);
    }

    var spec = this.databaseClient.sql(query.toString());
    for (Map.Entry<String, Object> entry : params.entrySet()) {
      spec = spec.bind(entry.getKey(), entry.getValue());
    }
    return spec.map(row -> row.get(0, Long.class)).one();
  }

  public Flux<MerchantCategoryEntity> findAllMerchantCategory(
      UUID merchantId, String search, Pageable pageable) {
    HashMap<String, Object> params = new HashMap<>();
    StringBuilder query = new StringBuilder();
    query
        .append("SELECT * FROM ")
        .append(Constants.SCHEMA)
        .append(".")
        .append(Constants.TABLE_MERCHANT_CATEGORY);
    query.append(" WHERE deleted = false AND merchant_id = :merchantId");
    params.put("merchantId", merchantId);

    if (search != null && !search.isBlank()) {
      query.append(" AND (name_uz ILIKE :search OR name_ru ILIKE :search OR name_en ILIKE :search)");
      params.put("search", "%" + search + "%");
    }

    if (pageable != null) {
      if (pageable.getSort().isSorted()) {
        query.append(" ORDER BY ");
        String sorting =
            pageable.getSort().stream()
                .map(order -> order.getProperty() + " " + (order.isAscending() ? "asc" : "desc"))
                .collect(Collectors.joining(", "));
        query.append(PageUtil.toSnakeCase(sorting));
      }
      query
          .append(" LIMIT ")
          .append(pageable.getPageSize())
          .append(" OFFSET ")
          .append(pageable.getOffset());
    }

    var spec = this.databaseClient.sql(query.toString());
    for (Map.Entry<String, Object> entry : params.entrySet()) {
      spec = spec.bind(entry.getKey(), entry.getValue());
    }
    return spec.map(RowMappers.MERCHANT_CATEGORY_MAPPING_FUNCTION).all();
  }

  public Mono<Long> findAllMerchantCategoryCount(UUID merchantId, String search) {
    HashMap<String, Object> params = new HashMap<>();
    StringBuilder query = new StringBuilder();
    query
        .append("SELECT count(*) FROM ")
        .append(Constants.SCHEMA)
        .append(".")
        .append(Constants.TABLE_MERCHANT_CATEGORY);
    query.append(" WHERE deleted = false AND merchant_id = :merchantId");
    params.put("merchantId", merchantId);

    if (search != null && !search.isBlank()) {
      query.append(" AND (name_uz ILIKE :search OR name_ru ILIKE :search OR name_en ILIKE :search)");
      params.put("search", "%" + search + "%");
    }

    var spec = this.databaseClient.sql(query.toString());
    for (Map.Entry<String, Object> entry : params.entrySet()) {
      spec = spec.bind(entry.getKey(), entry.getValue());
    }
    return spec.map(row -> row.get(0, Long.class)).one();
  }
}
