package co.com.talentpool.routereactive.usecase.capacitytechnology;

import co.com.talentpool.routereactive.model.capacitytechnology.CapacityTechnology;
import co.com.talentpool.routereactive.model.capacitytechnology.gateways.CapacityTechnologyRepository;
import co.com.talentpool.routereactive.model.technology.gateways.TechnologyRepository;
import co.com.talentpool.routereactive.usecase.capacitytechnology.dto.CapacityResponse;
import co.com.talentpool.routereactive.usecase.capacitytechnology.dto.TechnologyResponse;
import co.com.talentpool.routereactive.usecase.capacitytechnology.enums.CapacityTechnologyError;
import co.com.talentpool.routereactive.usecase.capacitytechnology.utils.CapacityTechnologyValidator;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Set;

@RequiredArgsConstructor
public class CapacityTechnologyUseCase {

    private final CapacityTechnologyRepository capacityTechnologyRepository;
    private final TechnologyRepository technologyRepository;

    public Flux<CapacityTechnology> saveAll(List<CapacityTechnology> capacityTechnologies) {
        return Flux.fromIterable(capacityTechnologies)
                .flatMap(capacityTechnology ->
                        CapacityTechnologyValidator.validate(capacityTechnology)
                                .then(
                                        capacityTechnologyRepository.findByCapacityIdAndTechnologyId(
                                                        capacityTechnology.getCapacityId(),
                                                        capacityTechnology.getTechnologyId()
                                                )
                                                .flatMap(existing -> Mono.<CapacityTechnology>error(
                                                        new IllegalArgumentException(
                                                                String.format("%s%s-%s",
                                                                        CapacityTechnologyError.CAPACITY_AND_TECHNOLOGY_EXISTS.getMessage(),
                                                                        capacityTechnology.getCapacityId(),
                                                                        capacityTechnology.getTechnologyId()
                                                                )
                                                        )))
                                                .switchIfEmpty(Mono.defer(() -> capacityTechnologyRepository.save(capacityTechnology)))
                                )
                );
    }

    public Mono<CapacityResponse> getByCapacityId(Long id) {
        if (id == null || id <= 0) {
            return Mono.error(new IllegalArgumentException(CapacityTechnologyError.INVALID_ID.getMessage()));
        }
        return capacityTechnologyRepository.findByCapacityId(id)
                .flatMap(capacityTechnologies -> {
                    if (capacityTechnologies.isEmpty()) {
                        return Mono.empty();
                    }
                    return Flux.fromIterable(capacityTechnologies)
                            .flatMap(capacityTechnology ->
                                    technologyRepository.findById(capacityTechnology.getTechnologyId())
                            )
                            .collectList()
                            .map(technologies -> {
                                Set<TechnologyResponse> technologyResponses = technologies.stream()
                                        .map(technology -> TechnologyResponse.builder()
                                                .id(technology.getId())
                                                .name(technology.getName())
                                                .build())
                                        .collect(java.util.stream.Collectors.toSet());
                                return CapacityResponse.builder()
                                        .idCapacity(id)
                                        .technologies(technologyResponses)
                                        .build();
                            });
                })
                .switchIfEmpty(Mono.error(new IllegalArgumentException(CapacityTechnologyError.NOT_FOUND.getMessage())));
    }

}
