package co.com.talentpool.routereactive.model.capacitytechnology;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class CapacityTechnology {
    private Long id;
    private Long capacityId;
    private Long technologyId;
}
