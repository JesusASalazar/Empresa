package laboral.mvc.view.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SueldoBaseDTO {
    private Integer categoria;
    private Integer baseSalarial;
}
