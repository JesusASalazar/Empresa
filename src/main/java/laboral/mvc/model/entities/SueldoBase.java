package laboral.mvc.model.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity(name = "bases_salariales")
public class SueldoBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoria;
    @Column(name = "base", nullable = false, unique = true)
    private Integer baseSalarial;
    @OneToMany(mappedBy = "baseSalarial")
    private List<Nomina> nominas;
}
