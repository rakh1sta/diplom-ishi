package uz.mimsoft.menu.service.product.model.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;
import uz.mimsoft.menu.service.common.util.restaurant.CountryCategoryResponse;
import uz.mimsoft.menu.service.product.domain.CategoryEntity;
import uz.mimsoft.menu.service.product.model.request.CategoryRequest;
import uz.mimsoft.menu.service.product.model.response.CategoryResponse;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = InstantMapper.class)
public abstract class CategoryMapper {
  public static final CategoryMapper INSTANCE = Mappers.getMapper(CategoryMapper.class);

  @Mapping(target = "name.uz", source = "nameUz")
  @Mapping(target = "name.en", source = "nameEn")
  @Mapping(target = "name.ru", source = "nameRu")
  public abstract CategoryResponse toResponse(CategoryEntity entity);

  @Mapping(target = "name.uz", source = "entity.nameUz")
  @Mapping(target = "name.en", source = "entity.nameEn")
  @Mapping(target = "name.ru", source = "entity.nameRu")
  @Mapping(target = "id", source = "entity.id")
  public abstract CategoryResponse toResponse(
      CategoryEntity entity, CountryCategoryResponse country);

  @Mapping(target = "nameUz", source = "name.uz")
  @Mapping(target = "nameEn", source = "name.en")
  @Mapping(target = "nameRu", source = "name.ru")
  public abstract CategoryEntity toEntity(CategoryRequest request);

  @Mapping(target = "nameUz", source = "name.uz")
  @Mapping(target = "nameEn", source = "name.en")
  @Mapping(target = "nameRu", source = "name.ru")
  public abstract CategoryEntity toEntity(
      @MappingTarget CategoryEntity entity, CategoryRequest request);
}
