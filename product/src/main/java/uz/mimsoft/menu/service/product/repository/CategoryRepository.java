package uz.mimsoft.menu.service.product.repository;

import java.util.UUID;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import uz.mimsoft.menu.service.product.domain.CategoryEntity;

@Repository
public interface CategoryRepository extends R2dbcRepository<CategoryEntity, UUID> {
    Flux<CategoryEntity> findAllByDeletedFalse(Pageable pageable);
}
