package uz.mimsoft.menu.service.order.repository;

import java.util.*;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.util.PageUtil;
import uz.mimsoft.menu.service.common.util.order.OrderStatus;
import uz.mimsoft.menu.service.common.util.order.PaymentType;
import uz.mimsoft.menu.service.common.util.order.PreparationType;
import uz.mimsoft.menu.service.order.domain.OrderEntity;
import uz.mimsoft.menu.service.order.util.Constants;

@Repository
@RequiredArgsConstructor
public class CustomRepository {
  private final DatabaseClient databaseClient;

  public Flux<OrderEntity> findAllOrderByUserId(
      UUID userId,
      OrderStatus status,
      PaymentType paymentType,
      PreparationType preparationType,
      Pageable pageable) {
    HashMap<String, Object> params = new HashMap<>();
    StringBuilder query = new StringBuilder();
    query.append("SELECT * FROM ");
    query.append(Constants.SCHEMA + "." + Constants.TABLE_ORDER);
    query.append(" WHERE user_id = :userId");
    params.put("userId", userId);

    if (status != null) {
      query.append(" AND status = :status");
      params.put("status", status.name());
    }
    if (paymentType != null) {
      query.append(" AND payment_type = :paymentType");
      params.put("paymentType", paymentType.name());
    }
    if (preparationType != null) {
      query.append(" AND preparation_type = :preparationType");
      params.put("preparationType", preparationType.name());
    }
    if (pageable != null) {
      if (Objects.equals(pageable.getSort().isSorted(), Boolean.TRUE)) {
        query.append(" ORDER BY ");
        String sorting =
            pageable.getSort().stream()
                .map(order -> order.getProperty() + " " + (order.isAscending() ? "asc" : "desc"))
                .collect(Collectors.joining(", "));
        query.append(PageUtil.toSnakeCase(sorting));
      }
      query
          .append(" LIMIT ")
          .append(pageable.getPageSize())
          .append(" OFFSET ")
          .append(pageable.getOffset());
    }

    var spec = this.databaseClient.sql(query.toString());

    for (Map.Entry<String, Object> entry : params.entrySet()) {
      spec = spec.bind(entry.getKey(), entry.getValue());
    }
    return spec.map(RowMappers.ORDER_MAPPING_FUNCTION).all();
  }

  public Mono<Long> findAllOrderByUserIdCount(
      UUID userId, OrderStatus status, PaymentType paymentType, PreparationType preparationType) {
    HashMap<String, Object> params = new HashMap<>();
    StringBuilder query = new StringBuilder();
    query.append("SELECT count(*) FROM ");
    query.append(Constants.SCHEMA + "." + Constants.TABLE_ORDER);
    query.append(" WHERE user_id = :userId");
    params.put("userId", userId);

    if (status != null) {
      query.append(" AND status = :status");
      params.put("status", status.name());
    }
    if (paymentType != null) {
      query.append(" AND payment_type = :paymentType");
      params.put("paymentType", paymentType.name());
    }
    if (preparationType != null) {
      query.append(" AND preparation_type = :preparationType");
      params.put("preparationType", preparationType.name());
    }

    var spec = this.databaseClient.sql(query.toString());

    for (Map.Entry<String, Object> entry : params.entrySet()) {
      spec = spec.bind(entry.getKey(), entry.getValue());
    }
    return spec.map(row -> row.get(0, Long.class)).one();
  }
}
