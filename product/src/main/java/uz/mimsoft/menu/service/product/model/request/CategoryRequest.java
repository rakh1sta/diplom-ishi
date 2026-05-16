package uz.mimsoft.menu.service.product.model.request;

import java.util.UUID;
import org.apache.http.util.Asserts;
import org.immutables.builder.Builder;
import uz.mimsoft.menu.service.common.util.TextModel;

public record CategoryRequest(UUID id, TextModel name, UUID countryId) {
  @Builder.Constructor
  public CategoryRequest {
    Asserts.notNull(countryId, "country id cannot be null");
  }
}
