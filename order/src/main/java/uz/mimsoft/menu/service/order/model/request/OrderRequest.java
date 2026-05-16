package uz.mimsoft.menu.service.order.model.request;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.immutables.builder.Builder;
import org.springframework.util.Assert;
import uz.mimsoft.menu.service.common.exception.BadRequestException;
import uz.mimsoft.menu.service.common.exception.handler.ErrorCode;
import uz.mimsoft.menu.service.common.util.CommonUtils;
import uz.mimsoft.menu.service.common.util.order.PaymentType;
import uz.mimsoft.menu.service.common.util.order.PreparationType;
import uz.mimsoft.menu.service.common.util.restaurant.BranchResponse;
import uz.mimsoft.menu.service.common.util.restaurant.MerchantResponse;
import uz.mimsoft.menu.service.common.util.user.UserResponse;

public record OrderRequest(
    UUID id,
    MerchantResponse merchant,
    BranchResponse branch,
    UserResponse user,
    String userPhone,
    Integer dinersCount,
    PreparationType orderPreparationType,
    Instant orderPreparationTime,
    PaymentType paymentType,
    List<ProductItemRequest> products,
    Double totalPrice) {
  @Builder.Constructor
  public OrderRequest {
    Assert.notNull(merchant.id(), "merchant id is required");
    Assert.notNull(branch.id(), "branch id is required");
    Assert.notNull(userPhone, "user phone is required");
    Assert.notNull(paymentType, "Preparation type is required");
    Assert.notNull(paymentType, "Payment type is required");
    Assert.isTrue(!products.isEmpty(), "Product is required");
    Assert.isTrue(dinersCount > 0, "DinersCount should be greater than 0");
    Assert.isTrue(
        orderPreparationTime == null || orderPreparationTime.isAfter(Instant.now()),
        "Order preparation time, if specified, must be in the future");
    Assert.notNull(totalPrice, "Total price is required");
    if (!CommonUtils.validateUzPhoneNumber(userPhone)) {
      throw new BadRequestException(ErrorCode.INVALID_PHONE_NUMBER_CODE, "Invalid phone number");
    }
  }
}
