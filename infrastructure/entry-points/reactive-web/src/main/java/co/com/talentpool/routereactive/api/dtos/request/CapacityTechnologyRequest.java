package co.com.talentpool.routereactive.api.dtos.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CapacityTechnologyRequest {
    private Long capacityId;
    private Long technologyId;
}
