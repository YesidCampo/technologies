package co.com.talentpool.routereactive.api.dtos.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CapacityTechnologyResponse {
    private Long id;
    private Long capacityId;
    private Long technologyId;
}
