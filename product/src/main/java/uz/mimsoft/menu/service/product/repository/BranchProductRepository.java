package uz.mimsoft.menu.service.product.repository;

import java.util.UUID;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.product.domain.BranchProductEntity;

@Repository
public interface BranchProductRepository extends R2dbcRepository<BranchProductEntity, UUID> {
    Flux<BranchProductEntity> findAllByMerchantIdAndBranchIdAndDeletedFalse(UUID merchantId, UUID branchId);
    Flux<BranchProductEntity> findAllByMerchantIdAndProductIdAndDeletedFalse(UUID merchantId, UUID productId);
    Mono<BranchProductEntity> findByMerchantIdAndBranchIdAndProductIdAndDeletedFalse(UUID merchantId, UUID branchId, UUID productId);
}
