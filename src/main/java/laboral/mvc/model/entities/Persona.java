package laboral.mvc.model.entities;

import laboral.rules.enums.Sexo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@MappedSuperclass
public abstract class Persona {
    @Id
    private String dni;
    @Column(nullable = false, length = 25)
	private String nombre;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Sexo sexo;
}
