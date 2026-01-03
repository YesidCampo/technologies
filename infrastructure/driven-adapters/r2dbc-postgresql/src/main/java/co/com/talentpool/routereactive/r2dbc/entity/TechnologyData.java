package co.com.talentpool.routereactive.r2dbc.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("tecnologies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class TechnologyData {

    @Id
    private Long id;

    @Column("name")
    private String name;

    @Column("description")
    private String description;
}
