package uz.mimsoft.menu.service.product.repository;

import java.util.UUID;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import uz.mimsoft.menu.service.product.domain.MerchantCategoryEntity;

@Repository
public interface MerchantCategoryRepository extends R2dbcRepository<MerchantCategoryEntity, UUID> {
    Flux<MerchantCategoryEntity> findAllByMerchantIdAndDeletedFalse(UUID merchantId, Pageable pageable);
}
