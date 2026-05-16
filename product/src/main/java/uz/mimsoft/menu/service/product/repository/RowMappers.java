package uz.mimsoft.menu.service.product.repository;

import io.r2dbc.spi.Row;
import io.r2dbc.spi.RowMetadata;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.function.BiFunction;
import uz.mimsoft.menu.service.product.domain.CategoryEntity;
import uz.mimsoft.menu.service.product.domain.MerchantCategoryEntity;
import uz.mimsoft.menu.service.product.domain.ProductEntity;

public interface RowMappers {
  BiFunction<Row, RowMetadata, ProductEntity> PRODUCT_MAPPING_FUNCTION =
      (row, rowMetaData) -> {
        String[] imagesArray = row.get("images", String[].class);
        List<String> images = imagesArray != null ? Arrays.asList(imagesArray) : List.of();
        return new ProductEntity(
            row.get("id", UUID.class),
            row.get("merchant_id", UUID.class),
            row.get("merchant_category_id", UUID.class),
            row.get("category_id", UUID.class),
            row.get("name_uz", String.class),
            row.get("name_ru", String.class),
            row.get("name_en", String.class),
            row.get("description_uz", String.class),
            row.get("description_ru", String.class),
            row.get("description_en", String.class),
            row.get("price", Double.class),
            row.get("calories", Integer.class),
            row.get("proteins", Integer.class),
            row.get("fats", Integer.class),
            row.get("cars", Integer.class),
            images,
            row.get("deleted", Boolean.class),
            row.get("created_date", Instant.class),
            row.get("last_modified_date", Instant.class));
      };

  BiFunction<Row, RowMetadata, CategoryEntity> CATEGORY_MAPPING_FUNCTION =
      (row, rowMetaData) ->
          new CategoryEntity(
              row.get("id", UUID.class),
              row.get("name_uz", String.class),
              row.get("name_ru", String.class),
              row.get("name_en", String.class),
              row.get("search_count", Integer.class),
              row.get("country_id", UUID.class),
              row.get("deleted", Boolean.class),
              row.get("created_date", Instant.class),
              row.get("last_modified_date", Instant.class));

  BiFunction<Row, RowMetadata, MerchantCategoryEntity> MERCHANT_CATEGORY_MAPPING_FUNCTION =
      (row, rowMetaData) ->
          new MerchantCategoryEntity(
              row.get("id", UUID.class),
              row.get("merchant_id", UUID.class),
              row.get("name_uz", String.class),
              row.get("name_ru", String.class),
              row.get("name_en", String.class),
              row.get("deleted", Boolean.class),
              row.get("created_date", Instant.class),
              row.get("last_modified_date", Instant.class));
}
