package co.com.talentpool.routereactive.r2dbc.repository;

import co.com.talentpool.routereactive.r2dbc.entity.CapacityTechnologyEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CapacityTechnologyR2dbcRepository extends ReactiveCrudRepository<CapacityTechnologyEntity, Long>, ReactiveQueryByExampleExecutor<CapacityTechnologyEntity> {
    Flux<CapacityTechnologyEntity> findByCapacityId(Long capacityId);
    Mono<CapacityTechnologyEntity> findByCapacityIdAndTechnologyId(Long capacityId, Long technologyId);
}
