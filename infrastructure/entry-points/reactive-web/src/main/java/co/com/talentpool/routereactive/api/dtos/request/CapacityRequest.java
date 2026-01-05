package co.com.talentpool.routereactive.api.dtos.request;

import lombok.*;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CapacityRequest {
    private Long id;
    private String name;
    private String description;
    private Set<Long> technologies;
}
