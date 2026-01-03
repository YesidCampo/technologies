package co.com.talentpool.routereactive.usecase.technology.utils;

import co.com.talentpool.routereactive.model.technology.Technology;
import co.com.talentpool.routereactive.usecase.technology.enums.TechnologyError;
import reactor.core.publisher.Mono;

public class TechnologyValidator {
    public static Mono<Technology> validate(Technology tecnology) {
        if (tecnology.getName() == null || tecnology.getName().trim().isEmpty()) {
            return Mono.error(new IllegalArgumentException(TechnologyError.NAME_REQUIRED.getMessage()));
        }
        if (tecnology.getName().length() > 50) {
            return Mono.error(new IllegalArgumentException(TechnologyError.NAME_TOO_LONG.getMessage()));
        }
        if (tecnology.getDescription() == null || tecnology.getDescription().trim().isEmpty()) {
            return Mono.error(new IllegalArgumentException(TechnologyError.DESCRIPTION_REQUIRED.getMessage()));
        }
        if (tecnology.getDescription().length() > 90) {
            return Mono.error(new IllegalArgumentException(TechnologyError.DESCRIPTION_TOO_LONG.getMessage()));
        }
        return Mono.just(tecnology);
    }
}
