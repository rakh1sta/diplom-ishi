package uz.mimsoft.menu.service.product.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import uz.mimsoft.menu.service.product.domain.ProductEntity;

@Repository
public interface ProductRepository extends R2dbcRepository<ProductEntity, UUID> {
    Flux<ProductEntity> findAllByMerchantIdAndDeletedFalse(UUID merchantId, Pageable pageable);
    Flux<ProductEntity> findAllByIdInAndDeletedFalse(List<UUID> ids);
}
