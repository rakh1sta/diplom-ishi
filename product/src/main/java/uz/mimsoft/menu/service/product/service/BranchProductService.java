package uz.mimsoft.menu.service.product.service;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.util.product.ProductResponse;
import uz.mimsoft.menu.service.common.util.restaurant.BranchResponse;
import uz.mimsoft.menu.service.product.domain.BranchProductEntity;
import uz.mimsoft.menu.service.product.feign.RestaurantServiceClient;
import uz.mimsoft.menu.service.product.model.mapper.ProductMapper;
import uz.mimsoft.menu.service.product.repository.BranchProductRepository;
import uz.mimsoft.menu.service.product.repository.ProductRepository;

@Log4j2
@Service
@RequiredArgsConstructor
public class BranchProductService {
    private final BranchProductRepository repository;
    private final ProductRepository productRepository;
    private final RestaurantServiceClient restaurantServiceClient;

    public Flux<ProductResponse> getAllByBranch(UUID merchantId, UUID branchId) {
        return repository.findAllByMerchantIdAndBranchIdAndDeletedFalse(merchantId, branchId)
                .flatMap(bp -> productRepository.findById(bp.getProductId()))
                .map(ProductMapper.INSTANCE::toResponse);
    }

    public Flux<BranchResponse> getAllByProduct(UUID merchantId, UUID productId) {
        return repository.findAllByMerchantIdAndProductIdAndDeletedFalse(merchantId, productId)
                .map(BranchProductEntity::getBranchId)
                .collectList()
                .flatMapMany(restaurantServiceClient::findAllBranchInList);
    }

    public Mono<Void> createBranchProduct(UUID merchantId, UUID branchId, UUID productId) {
        return repository.findByMerchantIdAndBranchIdAndProductIdAndDeletedFalse(merchantId, branchId, productId)
                .switchIfEmpty(repository.save(new BranchProductEntity(merchantId, branchId, productId)))
                .then();
    }

    public Mono<Void> deleteBranchProduct(UUID merchantId, UUID branchId, UUID productId) {
        return repository.findByMerchantIdAndBranchIdAndProductIdAndDeletedFalse(merchantId, branchId, productId)
                .flatMap(bp -> {
                    bp.setDeleted(true);
                    return repository.save(bp);
                })
                .then();
    }
}
