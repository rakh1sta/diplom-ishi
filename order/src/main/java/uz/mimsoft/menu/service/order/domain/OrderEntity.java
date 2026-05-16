package uz.mimsoft.menu.service.order.domain;

import java.time.Instant;
import java.util.UUID;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.relational.core.mapping.Table;
import uz.mimsoft.menu.service.common.util.order.OrderStatus;
import uz.mimsoft.menu.service.common.util.order.PaymentType;
import uz.mimsoft.menu.service.common.util.order.PreparationType;
import uz.mimsoft.menu.service.order.util.Constants;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@ToString
@Table(schema = Constants.SCHEMA, name = Constants.TABLE_ORDER)
public class OrderEntity {
  @Id private UUID id;

  private String number;
  private UUID merchantId;
  private UUID branchId;
  private UUID userId;
  private String userPhone;
  private Integer dinersCount;

  private PreparationType orderPreparationType;
  private Instant orderPreparationTime;
  private OrderStatus orderStatus = OrderStatus.REQUESTED;
  private String reason;
  private PaymentType paymentType;
  private Double totalPrice;

  private String telegramMessageUz;
  private String telegramMessageEn;
  private String telegramMessageRu;

  private Boolean deleted = Boolean.FALSE;
  @CreatedDate private Instant createdDate;
  @LastModifiedDate private Instant lastModifiedDate;
}
