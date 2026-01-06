package co.com.talentpool.routereactive.usecase.capacitytechnology.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@Builder
public class CapacityResponse {
    private Long idCapacity;
    private Set<TechnologyResponse> technologies;
}
