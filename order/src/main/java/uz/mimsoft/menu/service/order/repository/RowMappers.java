package uz.mimsoft.menu.service.order.repository;

import io.r2dbc.spi.Row;
import io.r2dbc.spi.RowMetadata;
import java.time.Instant;
import java.util.UUID;
import java.util.function.BiFunction;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;
import uz.mimsoft.menu.service.common.util.order.OrderStatus;
import uz.mimsoft.menu.service.common.util.order.PaymentType;
import uz.mimsoft.menu.service.common.util.order.PreparationType;
import uz.mimsoft.menu.service.order.domain.OrderEntity;

public interface RowMappers {
  Jackson2ObjectMapperBuilder objectMapper = new Jackson2ObjectMapperBuilder();
  BiFunction<Row, RowMetadata, OrderEntity> ORDER_MAPPING_FUNCTION =
      (row, rowMetaData) ->
          new OrderEntity(
              row.get("id", UUID.class),
              row.get("number", String.class),
              row.get("merchant_id", UUID.class),
              row.get("branch_id", UUID.class),
              row.get("user_id", UUID.class),
              row.get("user_phone", String.class),
              row.get("diners_count", Integer.class),
              PreparationType.valueOf(row.get("order_preparation_type", String.class)),
              row.get("order_preparation_time", Instant.class),
              OrderStatus.valueOf(row.get("order_status", String.class)),
              row.get("reason", String.class),
              PaymentType.valueOf(row.get("payment_type", String.class)),
              row.get("total_price", Double.class),
              row.get("telegram_message_uz", String.class),
              row.get("telegram_message_en", String.class),
              row.get("telegram_message_ru", String.class),
              row.get("deleted", Boolean.class),
              row.get("created_date", Instant.class),
              row.get("last_modified_date", Instant.class));
}
