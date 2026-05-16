package uz.mimsoft.menu.service.product.service;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.util.product.ProductResponse;
import uz.mimsoft.menu.service.product.domain.ProductEntity;
import uz.mimsoft.menu.service.product.model.mapper.ProductMapper;
import uz.mimsoft.menu.service.product.model.request.ProductRequest;
import uz.mimsoft.menu.service.product.repository.CustomRepository;
import uz.mimsoft.menu.service.product.repository.ProductRepository;

@Log4j2
@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repository;
    private final CustomRepository customRepository;

    public Mono<Page<ProductResponse>> getAllProduct(
            UUID merchantId, String search, List<UUID> foodCategoryId, 
            List<UUID> branchId, List<UUID> merchantCategoryId, Pageable pageable) {

        return customRepository.findAllProduct(merchantId, search, foodCategoryId, branchId, merchantCategoryId, pageable)
                .map(ProductMapper.INSTANCE::toResponse)
                .collectList()
                .zipWith(customRepository.findAllProductCount(merchantId, search, foodCategoryId, branchId, merchantCategoryId))
                .map(tuple -> new PageImpl<>(tuple.getT1(), pageable, tuple.getT2()));
    }


    public Mono<ProductResponse> getById(UUID merchantId, UUID id) {
        return repository.findById(id)
                .filter(entity -> !entity.getDeleted() && (merchantId == null || entity.getMerchantId().equals(merchantId)))
                .map(ProductMapper.INSTANCE::toResponse);
    }

    public Mono<ProductResponse> createProduct(ProductRequest request) {
        ProductEntity entity = ProductMapper.INSTANCE.toEntity(request);
        return repository.save(entity)
                .map(ProductMapper.INSTANCE::toResponse);
    }

    public Mono<ProductResponse> updateProduct(UUID id, ProductRequest request) {
        return repository.findById(id)
                .flatMap(existing -> {
                    ProductMapper.INSTANCE.toEntity(existing, request);
                    return repository.save(existing);
                })
                .map(ProductMapper.INSTANCE::toResponse);
    }

    public Mono<Void> deleteProduct(UUID merchantId, UUID id) {
        return repository.findById(id)
                .filter(entity -> entity.getMerchantId().equals(merchantId))
                .flatMap(entity -> {
                    entity.setDeleted(true);
                    return repository.save(entity);
                })
                .then();
    }

    public Flux<ProductResponse> getAllProductInList(List<UUID> uuids) {
        return repository.findAllByIdInAndDeletedFalse(uuids)
                .map(ProductMapper.INSTANCE::toResponse);
    }
}
