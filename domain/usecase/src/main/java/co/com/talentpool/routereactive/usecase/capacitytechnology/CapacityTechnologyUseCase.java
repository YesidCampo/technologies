package co.com.talentpool.routereactive.usecase.capacitytechnology;

import co.com.talentpool.routereactive.model.capacitytechnology.CapacityTechnology;
import co.com.talentpool.routereactive.model.capacitytechnology.gateways.CapacityTechnologyRepository;
import co.com.talentpool.routereactive.usecase.capacitytechnology.enums.CapacityTechnologyError;
import co.com.talentpool.routereactive.usecase.capacitytechnology.utils.CapacityTechnologyValidator;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RequiredArgsConstructor
public class CapacityTechnologyUseCase {

    private final CapacityTechnologyRepository capacityTechnologyRepository;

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
}
