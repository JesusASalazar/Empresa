package laboral.mvc.view.map;

import laboral.mvc.model.entities.SueldoBase;
import laboral.mvc.view.dto.SueldoBaseDTO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SueldoBaseMapper implements LaboralMapper<SueldoBase, SueldoBaseDTO> {

    @Override
    public SueldoBaseDTO toDTO(SueldoBase entity) {
        return SueldoBaseDTO.builder()
                .categoria(entity.getCategoria())
                .baseSalarial(entity.getBaseSalarial())
                .build();
    }

    @Override
    public List<SueldoBaseDTO> toDTO(List<SueldoBase> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public SueldoBase toEntity(SueldoBaseDTO dto) {
        return SueldoBase.builder()
                .categoria(dto.getCategoria())
                .baseSalarial(dto.getBaseSalarial())
                .build();
    }

    @Override
    public List<SueldoBase> toEntity(List<SueldoBaseDTO> dtos) {
        return dtos.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }
}
