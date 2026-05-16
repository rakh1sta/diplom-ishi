package uz.mimsoft.menu.service.product.service;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.product.domain.MerchantCategoryEntity;
import uz.mimsoft.menu.service.product.model.mapper.MerchantCategoryMapper;
import uz.mimsoft.menu.service.product.model.request.MerchantCategoryModel;
import uz.mimsoft.menu.service.product.repository.CustomRepository;
import uz.mimsoft.menu.service.product.repository.MerchantCategoryRepository;

@Log4j2
@Service
@RequiredArgsConstructor
public class MerchantCategoryService {
    private final MerchantCategoryRepository repository;
    private final CustomRepository customRepository;

    public Mono<Page<MerchantCategoryModel>> getAllCategory(UUID merchantId, String search, Pageable pageable) {
        return customRepository.findAllMerchantCategory(merchantId, search, pageable)
                .map(MerchantCategoryMapper.INSTANCE::toResponse)
                .collectList()
                .zipWith(customRepository.findAllMerchantCategoryCount(merchantId, search))
                .map(tuple -> new PageImpl<>(tuple.getT1(), pageable, tuple.getT2()));
    }


    public Mono<MerchantCategoryModel> createCategory(MerchantCategoryModel request) {
        MerchantCategoryEntity entity = MerchantCategoryMapper.INSTANCE.toEntity(request);
        if (request.id() != null) {
            return repository.findById(request.id())
                    .flatMap(existing -> {
                        MerchantCategoryMapper.INSTANCE.toEntity(existing, request);
                        return repository.save(existing);
                    })
                    .map(MerchantCategoryMapper.INSTANCE::toResponse);
        }
        return repository.save(entity)
                .map(MerchantCategoryMapper.INSTANCE::toResponse);
    }

    public Mono<Void> deleteCategory(UUID id) {
        return repository.findById(id)
                .flatMap(entity -> {
                    entity.setDeleted(true);
                    return repository.save(entity);
                })
                .then();
    }
}
