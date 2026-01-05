package co.com.talentpool.routereactive.r2dbc.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table("capacity_technology")
public class CapacityTechnologyEntity {
    @Id
    private Long id;
    private Long capacityId;
    private Long technologyId;
}