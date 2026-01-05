package co.com.talentpool.routereactive.usecase.technology;

import co.com.talentpool.routereactive.model.technology.Technology;
import co.com.talentpool.routereactive.model.technology.gateways.TechnologyRepository;
import co.com.talentpool.routereactive.usecase.technology.enums.TechnologyError;
import co.com.talentpool.routereactive.usecase.technology.utils.TechnologyValidator;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class TechnologyUseCase {

    private final TechnologyRepository technologyRepository;

    public Mono<Technology> save(Technology technology) {
        return TechnologyValidator.validate(technology)
                .flatMap(t -> technologyRepository.findByName(t.getName())
                        .flatMap(existing -> Mono.<Technology>error(new IllegalArgumentException(TechnologyError.NAME_ALREADY_EXISTS.getMessage())))
                        .switchIfEmpty(Mono.defer(() -> technologyRepository.save(t)))
                );
    }

    public Mono<Technology> findById(Long id) {
        if (id == null || id <= 0) {
            return Mono.error(new IllegalArgumentException(TechnologyError.INVALID_ID.getMessage()));
        }
        return technologyRepository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException(TechnologyError.NOT_FOUND.getMessage())));
    }

}
