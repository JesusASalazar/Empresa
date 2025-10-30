package laboral.mvc.view.map;

import laboral.mvc.model.entities.Empleado;
import laboral.mvc.view.dto.EmpleadoDTO;
import laboral.rules.enums.Sexo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EmpleadoMapper implements LaboralMapper<Empleado, EmpleadoDTO> {

    @Override
    public EmpleadoDTO toDTO(Empleado entity) {
        if (entity == null) {
            return null;
        }

        return EmpleadoDTO.builder()
                .dni(entity.getDni())
                .nombre(entity.getNombre())
                .sexo(entity.getSexo().sex)
                .categoria(entity.getCategoria())
                .anyos(entity.getAnyos())
                .sueldo(entity.getNomina().getSueldo())
                .build();
    }

    @Override
    public List<EmpleadoDTO> toDTO(List<Empleado> entities) {
        if (entities == null) {
            return null;
        }

        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Empleado toEntity(EmpleadoDTO dto) {
        if (dto == null) {
            return null;
        }

        return Empleado.builder()
                .dni(dto.getDni())
                .nombre(dto.getNombre())
                .sexo(Sexo.fromChar(dto.getSexo()))
                .categoria(dto.getCategoria())
                .anyos(dto.getAnyos())
                // nomina se ignora, como en el MapStruct original
                .build();
    }

    @Override
    public List<Empleado> toEntity(List<EmpleadoDTO> dtos) {
        if (dtos == null) {
            return null;
        }

        return dtos.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }
}
