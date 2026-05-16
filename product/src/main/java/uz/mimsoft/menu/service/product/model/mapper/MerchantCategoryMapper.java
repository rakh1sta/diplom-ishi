package uz.mimsoft.menu.service.product.model.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;
import uz.mimsoft.menu.service.product.domain.MerchantCategoryEntity;
import uz.mimsoft.menu.service.product.model.request.MerchantCategoryModel;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = InstantMapper.class)
public abstract class MerchantCategoryMapper {
  public static final MerchantCategoryMapper INSTANCE =
      Mappers.getMapper(MerchantCategoryMapper.class);

  @Mapping(target = "name.uz", source = "nameUz")
  @Mapping(target = "name.en", source = "nameEn")
  @Mapping(target = "name.ru", source = "nameRu")
  public abstract MerchantCategoryModel toResponse(MerchantCategoryEntity entity);

  @Mapping(target = "nameUz", source = "name.uz")
  @Mapping(target = "nameEn", source = "name.en")
  @Mapping(target = "nameRu", source = "name.ru")
  public abstract MerchantCategoryEntity toEntity(MerchantCategoryModel request);

  @Mapping(target = "nameUz", source = "name.uz")
  @Mapping(target = "nameEn", source = "name.en")
  @Mapping(target = "nameRu", source = "name.ru")
  public abstract MerchantCategoryEntity toEntity(
      @MappingTarget MerchantCategoryEntity entity, MerchantCategoryModel request);
}
