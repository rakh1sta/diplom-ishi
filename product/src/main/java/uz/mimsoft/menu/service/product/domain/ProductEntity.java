package uz.mimsoft.menu.service.product.domain;

import java.time.Instant;
import java.util.List;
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
@Table(schema = Constants.SCHEMA, name = Constants.TABLE_PRODUCT)
public class ProductEntity {

  @Id private UUID id;

  private UUID merchantId;
  private UUID merchantCategoryId;
  private UUID categoryId;

  private String nameUz;
  private String nameRu;
  private String nameEn;
  private String descriptionUz;
  private String descriptionRu;
  private String descriptionEn;
  private Double price;
  private Integer calories;
  private Integer proteins;
  private Integer fats;
  private Integer cars;

  private List<String> images;

  private Boolean deleted = Boolean.FALSE;
  @CreatedDate private Instant createdDate;
  @LastModifiedDate private Instant lastModifiedDate;
}
