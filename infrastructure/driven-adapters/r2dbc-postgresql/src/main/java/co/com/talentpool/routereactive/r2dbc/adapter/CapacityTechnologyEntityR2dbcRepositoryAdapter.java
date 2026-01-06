package co.com.talentpool.routereactive.r2dbc.adapter;


import co.com.talentpool.routereactive.model.capacitytechnology.CapacityTechnology;
import co.com.talentpool.routereactive.model.capacitytechnology.gateways.CapacityTechnologyRepository;
import co.com.talentpool.routereactive.r2dbc.entity.CapacityTechnologyEntity;
import co.com.talentpool.routereactive.r2dbc.helper.ReactiveAdapterOperations;
import co.com.talentpool.routereactive.r2dbc.repository.CapacityTechnologyR2dbcRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.List;

@Repository
public class CapacityTechnologyEntityR2dbcRepositoryAdapter extends ReactiveAdapterOperations<
        CapacityTechnology,
        CapacityTechnologyEntity,
        Long,
        CapacityTechnologyR2dbcRepository
        > implements CapacityTechnologyRepository {

    public CapacityTechnologyEntityR2dbcRepositoryAdapter(CapacityTechnologyR2dbcRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, CapacityTechnology.class));
    }

    @Override
    public Mono<CapacityTechnology> save(CapacityTechnology capacityTechnology) {
        return super.save(capacityTechnology);
    }

    @Override
    public Mono<CapacityTechnology> findByCapacityIdAndTechnologyId(Long capacityId, Long technologyId) {
        return repository.findByCapacityIdAndTechnologyId(capacityId, technologyId)
                .map(entity -> mapper.map(entity, CapacityTechnology.class));
    }

    @Override
    public Mono<List<CapacityTechnology>> findByCapacityId(Long id) {
        return repository.findByCapacityId(id)
                .map(entity -> mapper.map(entity, CapacityTechnology.class)).collectList();
    }

}
