package laboral.mvc.view.map;

import laboral.mvc.model.entities.Nomina;
import laboral.mvc.view.dto.NominaDTO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class NominaMapper implements LaboralMapper<Nomina, NominaDTO> {

    @Override
    public NominaDTO toDTO(Nomina entity) {
        return NominaDTO.builder()
                .id(entity.getId())
                .empleadoDni(entity.getEmpleado().getDni())
                .sueldoBase(entity.getBaseSalarial().getBaseSalarial())
                .sueldo(entity.getSueldo())
                .build();
    }

    @Override
    public List<NominaDTO> toDTO(List<Nomina> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Nomina toEntity(NominaDTO dto) {
        return Nomina.builder()
                .id(dto.getId())
                .sueldo(dto.getSueldo())
                // empleado y baseSalarial se asignan fuera del mapper
                .build();
    }

    @Override
    public List<Nomina> toEntity(List<NominaDTO> dtos) {
        return dtos.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }
}
