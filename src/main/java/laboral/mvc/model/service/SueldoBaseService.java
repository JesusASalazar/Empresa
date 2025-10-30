package laboral.mvc.model.service;

import laboral.mvc.model.entities.SueldoBase;
import laboral.mvc.model.repository.SueldoBaseRepository;
import laboral.mvc.view.dto.SueldoBaseDTO;
import laboral.mvc.view.map.SueldoBaseMapper;
import laboral.rules.exceptions.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SueldoBaseService extends LaboralService<
        SueldoBaseRepository,
        SueldoBase,
        Integer,
        SueldoBaseDTO,
        SueldoBaseMapper
>{
    @Autowired
    public SueldoBaseService(SueldoBaseRepository repository, SueldoBaseMapper mapper) {
        super(repository, mapper);
    }

    public SueldoBase get(Integer categoria){
        return repository.findById(categoria).orElseThrow(EntityNotFoundException::new);
    }
}
