package uz.mimsoft.menu.service.product.model.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;
import uz.mimsoft.menu.service.common.util.product.ProductResponse;
import uz.mimsoft.menu.service.product.domain.ProductEntity;
import uz.mimsoft.menu.service.product.model.request.ProductRequest;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = InstantMapper.class)
public abstract class ProductMapper {
  public static final ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

  @Mapping(target = "name.uz", source = "nameUz")
  @Mapping(target = "name.en", source = "nameEn")
  @Mapping(target = "name.ru", source = "nameRu")
  @Mapping(target = "description.uz", source = "descriptionUz")
  @Mapping(target = "description.en", source = "descriptionEn")
  @Mapping(target = "description.ru", source = "descriptionRu")
  public abstract ProductResponse toResponse(ProductEntity entity);

  @Mapping(target = "nameUz", source = "name.uz")
  @Mapping(target = "nameEn", source = "name.en")
  @Mapping(target = "nameRu", source = "name.ru")
  @Mapping(target = "descriptionUz", source = "description.uz")
  @Mapping(target = "descriptionEn", source = "description.en")
  @Mapping(target = "descriptionRu", source = "description.ru")
  @Mapping(target = "id", ignore = true)
  public abstract ProductEntity toEntity(ProductRequest request);

  @Mapping(target = "nameUz", source = "name.uz")
  @Mapping(target = "nameEn", source = "name.en")
  @Mapping(target = "nameRu", source = "name.ru")
  @Mapping(target = "descriptionUz", source = "description.uz")
  @Mapping(target = "descriptionEn", source = "description.en")
  @Mapping(target = "descriptionRu", source = "description.ru")
  public abstract ProductEntity toEntity(
      @MappingTarget ProductEntity entity, ProductRequest request);
}
