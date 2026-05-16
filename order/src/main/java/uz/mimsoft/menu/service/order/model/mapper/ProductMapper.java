package uz.mimsoft.menu.service.order.model.mapper;

import java.util.UUID;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;
import uz.mimsoft.menu.service.common.util.restaurant.*;
import uz.mimsoft.menu.service.order.domain.ProductEntity;
import uz.mimsoft.menu.service.order.model.request.ProductItemRequest;
import uz.mimsoft.menu.service.order.model.response.ProductItemResponse;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = InstantMapper.class)
public abstract class ProductMapper {

  public static final ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "orderId", source = "orderId")
  @Mapping(target = "productId", source = "request.id")
  @Mapping(target = "nameUz", source = "request.name.uz")
  @Mapping(target = "nameEn", source = "request.name.en")
  @Mapping(target = "nameRu", source = "request.name.ru")
  @Mapping(target = "descriptionEn", source = "request.description.en")
  @Mapping(target = "descriptionRu", source = "request.description.ru")
  @Mapping(target = "descriptionUz", source = "request.description.uz")
  public abstract ProductEntity toEntity(UUID orderId, ProductItemRequest request);

  @Mapping(target = "name.uz", source = "nameUz")
  @Mapping(target = "name.en", source = "nameEn")
  @Mapping(target = "name.ru", source = "nameRu")
  @Mapping(target = "description.en", source = "descriptionEn")
  @Mapping(target = "description.ru", source = "descriptionRu")
  @Mapping(target = "description.uz", source = "descriptionUz")
  public abstract ProductItemResponse toResponse(final ProductEntity entity);
}
