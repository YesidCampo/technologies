package co.com.talentpool.routereactive.r2dbc.adapter;

import co.com.talentpool.routereactive.model.technology.Technology;
import co.com.talentpool.routereactive.model.technology.gateways.TechnologyRepository;
import co.com.talentpool.routereactive.r2dbc.entity.TechnologyData;
import co.com.talentpool.routereactive.r2dbc.helper.ReactiveAdapterOperations;
import co.com.talentpool.routereactive.r2dbc.repository.TechnologyR2dbcRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class TecnologyR2dbcRepositoryAdapter extends ReactiveAdapterOperations<
        Technology/* change for domain model */,
        TechnologyData/* change for adapter model */,
        Long,
        TechnologyR2dbcRepository
        > implements TechnologyRepository {

    public TecnologyR2dbcRepositoryAdapter(TechnologyR2dbcRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, Technology.class/* change for domain model */));
    }

    @Override
    public Mono<Technology> save(Technology technology) {
        return super.save(technology);
    }

    @Override
    public Mono<Technology> findByName(String name) {
        return repository.findByName(name).map(this::toEntity);
    }

    @Override
    public Mono<Technology> findById(Long id) {
        return repository.findById(id).map(this::toEntity);
    }


}
