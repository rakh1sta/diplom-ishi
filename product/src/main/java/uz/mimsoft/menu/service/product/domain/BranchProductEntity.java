package uz.mimsoft.menu.service.product.domain;

import java.time.Instant;
import java.util.UUID;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.relational.core.mapping.Table;
import uz.mimsoft.menu.service.product.util.Constants;

@Getter
@Setter
@ToString
@AllArgsConstructor
@RequiredArgsConstructor
@Table(schema = Constants.SCHEMA, name = Constants.TABLE_BRANCH_PRODUCT)
public class BranchProductEntity {

  @Id private UUID id;

  private UUID merchantId;
  private UUID productId;
  private UUID branchId;

  private Boolean deleted = Boolean.FALSE;
  @CreatedDate private Instant createdDate;
  @LastModifiedDate private Instant lastModifiedDate;

  public BranchProductEntity(UUID merchantId, UUID branchId, UUID productId) {
    this.merchantId = merchantId;
    this.productId = productId;
    this.branchId = branchId;
  }
}
