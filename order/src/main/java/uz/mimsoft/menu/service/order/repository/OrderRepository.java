package uz.mimsoft.menu.service.order.repository;

import java.util.UUID;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.order.domain.OrderEntity;

@Repository
public interface OrderRepository extends R2dbcRepository<OrderEntity, UUID> {
  Mono<OrderEntity> findByIdAndDeletedFalse(UUID id);

  Flux<OrderEntity> findAllByMerchantIdAndBranchIdAndDeletedFalse(UUID merchantId, UUID branchId);

  @Query(
      value =
          "select * from \"order\".\"order\" where merchant_id = :merchantId order by created_date desc limit 1 ")
  Mono<OrderEntity> findLastOrder(final UUID merchantId);
}
