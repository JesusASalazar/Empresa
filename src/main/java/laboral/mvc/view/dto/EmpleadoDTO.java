package laboral.mvc.view.dto;

import jakarta.validation.constraints.*;
import laboral.rules.enums.Sexo;
import laboral.rules.format.RegexPattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpleadoDTO {

    @NotNull
    @NotBlank
    @Pattern(regexp = RegexPattern.DNI)
    private String dni;
    @NotNull
    @NotBlank
    private String nombre;
    @NotNull
    @NotBlank
    @Pattern(regexp = RegexPattern.SEX)
    private Character sexo;
    @NotNull
    @Min(1)
    @Max(10)
    private Integer categoria;
    @PositiveOrZero
    private Integer anyos;
    private Double sueldo;
}
