package co.com.talentpool.routereactive.model.technology;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Technology {
    private Long id;
    private String name;
    private String description;
}
