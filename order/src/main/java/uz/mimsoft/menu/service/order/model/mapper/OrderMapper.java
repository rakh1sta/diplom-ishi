package uz.mimsoft.menu.service.order.model.mapper;

import java.util.List;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;
import uz.mimsoft.menu.service.common.util.order.OrderResponse;
import uz.mimsoft.menu.service.common.util.reply.OrderOperationReply;
import uz.mimsoft.menu.service.common.util.restaurant.*;
import uz.mimsoft.menu.service.common.util.user.UserResponse;
import uz.mimsoft.menu.service.order.domain.OrderEntity;
import uz.mimsoft.menu.service.order.model.request.OrderRequest;
import uz.mimsoft.menu.service.order.model.response.ProductItemResponse;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = InstantMapper.class)
public abstract class OrderMapper {

  public static final OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);

  @Mapping(target = "merchantId", source = "request.merchant.id")
  @Mapping(target = "branchId", source = "request.branch.id")
  @Mapping(target = "userId", source = "request.user.id")
  @Mapping(target = "number", source = "number")
  public abstract OrderEntity toEntity(OrderRequest request, String number);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  public abstract OrderEntity toEntity(
      final @MappingTarget OrderEntity entity, final OrderRequest request);

  @Mapping(target = "id", source = "entity.id")
  @Mapping(target = "products", source = "products")
  @Mapping(target = "createdDate", source = "entity.createdDate")
  public abstract OrderResponse toResponse(
      final OrderEntity entity, final List<ProductItemResponse> products);

  @Mapping(target = "id", source = "entity.id")
  @Mapping(target = "products", source = "products")
  @Mapping(target = "createdDate", source = "entity.createdDate")
  public abstract OrderResponse toResponse(
      final OrderEntity entity,
      final UserResponse user,
      final MerchantResponse merchant,
      final BranchResponse branch,
      final List<ProductItemResponse> products);

  @Mapping(target = "orderId", source = "id")
  @Mapping(target = "message.uz", source = "telegramMessageUz")
  @Mapping(target = "message.en", source = "telegramMessageEn")
  @Mapping(target = "message.ru", source = "telegramMessageRu")
  @Mapping(target = "preparationType", source = "orderPreparationType")
  @Mapping(target = "preparationTime", source = "orderPreparationTime")
  @Mapping(target = "status", source = "orderStatus")
  public abstract OrderOperationReply toResponse(final OrderEntity entity);
}
