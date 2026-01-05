package co.com.talentpool.routereactive.usecase.capacitytechnology.utils;

import co.com.talentpool.routereactive.model.capacitytechnology.CapacityTechnology;
import co.com.talentpool.routereactive.usecase.capacitytechnology.enums.CapacityTechnologyError;
import reactor.core.publisher.Mono;

public class CapacityTechnologyValidator {

    public static Mono<CapacityTechnology> validate(CapacityTechnology capacityTechnology) {
        if (capacityTechnology.getCapacityId() == null) {
            return Mono.error(new IllegalArgumentException(CapacityTechnologyError.CAPACITY_ID_REQUIRED.getMessage()));
        }
        if (capacityTechnology.getTechnologyId() == null) {
            return Mono.error(new IllegalArgumentException(CapacityTechnologyError.TECHNOLOGY_ID_REQUIRED.getMessage()));
        }
        return Mono.just(capacityTechnology);
    }

}
