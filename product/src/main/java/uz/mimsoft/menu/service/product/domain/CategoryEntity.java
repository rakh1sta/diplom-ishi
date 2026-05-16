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
@Table(schema = Constants.SCHEMA, name = Constants.TABLE_CATEGORY)
public class CategoryEntity { // global category on the main page

  @Id private UUID id;

  private String nameUz;
  private String nameRu;
  private String nameEn;
  private Integer searchCount = 0;
  private UUID countryId;

  private Boolean deleted = Boolean.FALSE;
  @CreatedDate private Instant createdDate;
  @LastModifiedDate private Instant lastModifiedDate;
}
