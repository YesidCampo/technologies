package co.com.talentpool.routereactive.r2dbc.repository;

import co.com.talentpool.routereactive.r2dbc.entity.TechnologyData;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface TechnologyR2dbcRepository extends ReactiveCrudRepository<TechnologyData, Long>, ReactiveQueryByExampleExecutor<TechnologyData> {
    Mono<TechnologyData> findByName(String name);
}
