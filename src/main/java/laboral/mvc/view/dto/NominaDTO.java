package laboral.mvc.view.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import laboral.mvc.model.entities.SueldoBase;
import laboral.rules.format.RegexPattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NominaDTO {
    private Long id;
    private String empleadoDni;
    private Integer sueldoBase;
    private Double sueldo;
}
