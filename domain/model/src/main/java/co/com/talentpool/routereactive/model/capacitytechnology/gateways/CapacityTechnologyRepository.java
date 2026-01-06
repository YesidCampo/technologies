package co.com.talentpool.routereactive.model.capacitytechnology.gateways;

import co.com.talentpool.routereactive.model.capacitytechnology.CapacityTechnology;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CapacityTechnologyRepository {
    Mono<CapacityTechnology> save(CapacityTechnology capacityTechnology);
    Mono<CapacityTechnology> findByCapacityIdAndTechnologyId(Long capacityId, Long technologyId);
    Mono<List<CapacityTechnology>> findByCapacityId(Long id);
}
