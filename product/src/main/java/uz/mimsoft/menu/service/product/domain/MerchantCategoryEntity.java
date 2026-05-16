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
@RequiredArgsConstructor
@AllArgsConstructor
@Table(schema = Constants.SCHEMA, name = Constants.TABLE_MERCHANT_CATEGORY)
public class MerchantCategoryEntity {

  @Id private UUID id;

  private UUID merchantId;

  private String nameUz;
  private String nameRu;
  private String nameEn;

  private Boolean deleted = Boolean.FALSE;
  @CreatedDate private Instant createdDate;
  @LastModifiedDate private Instant lastModifiedDate;
}
