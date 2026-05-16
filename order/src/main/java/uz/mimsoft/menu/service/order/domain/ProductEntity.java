package uz.mimsoft.menu.service.order.domain;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.relational.core.mapping.Table;
import uz.mimsoft.menu.service.order.util.Constants;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@ToString
@Table(schema = Constants.SCHEMA, name = Constants.TABLE_PRODUCT)
public class ProductEntity {
  @Id private UUID id;
  private UUID orderId;
  private UUID productId;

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

  private Long count;

  private Boolean deleted = Boolean.FALSE;
  @CreatedDate private Instant createdDate;
  @LastModifiedDate private Instant lastModifiedDate;
}
