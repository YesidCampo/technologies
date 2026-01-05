package co.com.talentpool.routereactive.model.technology.gateways;

import co.com.talentpool.routereactive.model.technology.Technology;
import reactor.core.publisher.Mono;

public interface TechnologyRepository {
    Mono<Technology> save(Technology technology);
    Mono<Technology> findByName(String name);
    Mono<Technology> findById(Long id);
}
