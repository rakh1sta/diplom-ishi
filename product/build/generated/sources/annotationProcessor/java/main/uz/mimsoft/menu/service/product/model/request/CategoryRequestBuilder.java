package uz.mimsoft.menu.service.product.model.request;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.NotThreadSafe;
import org.immutables.value.Generated;
import uz.mimsoft.menu.service.common.util.TextModel;

/**
 * {@code CategoryRequestBuilder} collects parameters and invokes the static factory method:
 * {@code new uz.mimsoft.menu.service.product.model.request.CategoryRequest(..)}.
 * Call the {@link #build()} method to get a result of type {@code uz.mimsoft.menu.service.product.model.request.CategoryRequest}.
 * <p><em>{@code CategoryRequestBuilder} is not thread-safe and generally should not be stored in a field or collection,
 * but instead used immediately to create instances.</em>
 */
@Generated(from = "uz.mimsoft.menu.service.product.model.request.CategoryRequest", generator = "Immutables")
@SuppressWarnings({"all"})
@SuppressFBWarnings
@ParametersAreNonnullByDefault
@javax.annotation.processing.Generated("org.immutables.processor.ProxyProcessor")
@NotThreadSafe
public final class CategoryRequestBuilder {
  private static final long INIT_BIT_ID = 0x1L;
  private static final long INIT_BIT_NAME = 0x2L;
  private static final long INIT_BIT_COUNTRY_ID = 0x4L;
  private long initBits = 0x7L;

  private @Nullable UUID id;
  private @Nullable TextModel name;
  private @Nullable UUID countryId;

  /**
   * Creates a {@code CategoryRequestBuilder} factory builder.
   * <pre>
   * new CategoryRequestBuilder()
   *    .id(UUID) // required {@code id}
   *    .name(uz.mimsoft.menu.service.common.util.TextModel) // required {@code name}
   *    .countryId(UUID) // required {@code countryId}
   *    .build();
   * </pre>
   */
  public CategoryRequestBuilder() {
  }

  /**
   * Initializes the value for the {@code id} attribute.
   * @param id The value for id 
   * @return {@code this} builder for use in a chained invocation
   */
  @CanIgnoreReturnValue 
  public final CategoryRequestBuilder id(UUID id) {
    this.id = Objects.requireNonNull(id, "id");
    initBits &= ~INIT_BIT_ID;
    return this;
  }

  /**
   * Initializes the value for the {@code name} attribute.
   * @param name The value for name 
   * @return {@code this} builder for use in a chained invocation
   */
  @CanIgnoreReturnValue 
  public final CategoryRequestBuilder name(TextModel name) {
    this.name = Objects.requireNonNull(name, "name");
    initBits &= ~INIT_BIT_NAME;
    return this;
  }

  /**
   * Initializes the value for the {@code countryId} attribute.
   * @param countryId The value for countryId 
   * @return {@code this} builder for use in a chained invocation
   */
  @CanIgnoreReturnValue 
  public final CategoryRequestBuilder countryId(UUID countryId) {
    this.countryId = Objects.requireNonNull(countryId, "countryId");
    initBits &= ~INIT_BIT_COUNTRY_ID;
    return this;
  }

  /**
   * Invokes {@code new uz.mimsoft.menu.service.product.model.request.CategoryRequest(..)} using the collected parameters and returns the result of the invocation
   * @return A result of type {@code uz.mimsoft.menu.service.product.model.request.CategoryRequest}
   * @throws java.lang.IllegalStateException if any required attributes are missing
   */
  public CategoryRequest build() {
    checkRequiredAttributes();
    return new CategoryRequest(id, name, countryId);
  }

  private boolean idIsSet() {
    return (initBits & INIT_BIT_ID) == 0;
  }

  private boolean nameIsSet() {
    return (initBits & INIT_BIT_NAME) == 0;
  }

  private boolean countryIdIsSet() {
    return (initBits & INIT_BIT_COUNTRY_ID) == 0;
  }

  private void checkRequiredAttributes() {
    if (initBits != 0) {
      throw new IllegalStateException(formatRequiredAttributesMessage());
    }
  }

  private String formatRequiredAttributesMessage() {
    List<String> attributes = new ArrayList<>();
    if (!idIsSet()) attributes.add("id");
    if (!nameIsSet()) attributes.add("name");
    if (!countryIdIsSet()) attributes.add("countryId");
    return "Cannot build CategoryRequest, some of required attributes are not set " + attributes;
  }
}
