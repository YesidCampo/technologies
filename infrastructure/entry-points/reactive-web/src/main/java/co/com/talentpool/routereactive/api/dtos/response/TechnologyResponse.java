package co.com.talentpool.routereactive.api.dtos.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class TechnologyResponse {
    private Long id;
    private String name;
    private String description;
}
