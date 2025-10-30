package laboral.mvc.model.service;

import laboral.mvc.model.entities.Empleado;
import laboral.mvc.model.entities.Nomina;
import laboral.mvc.model.entities.SueldoBase;
import laboral.mvc.model.repository.NominaRepository;
import laboral.mvc.model.repository.SueldoBaseRepository;
import laboral.mvc.view.dto.NominaDTO;
import laboral.mvc.view.map.NominaMapper;
import laboral.rules.exceptions.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NominaService extends LaboralService<NominaRepository, Nomina, Long, NominaDTO, NominaMapper> {

    private final int BASE_ANAUL = 5000;
    private final SueldoBaseService sueldoBaseService;

    @Autowired
    public NominaService(NominaRepository repository, NominaMapper nominaMapper, SueldoBaseService sueldoBaseService) {
        super(repository, nominaMapper);
        this.sueldoBaseService = sueldoBaseService;
    }

    private Integer getBaseSalarial(Integer categoria) {
        return sueldoBaseService.findById(categoria).getBaseSalarial();
    }

    private Double calcularSueldo(Integer baseSalarial, Integer anyos) {
        return (double) (baseSalarial + (BASE_ANAUL * anyos));
    }

    // GET
    public NominaDTO findByEmpleado(String dni) {
        Nomina nomina = repository.findByEmpleado_Dni(dni).orElseThrow(EntityNotFoundException::new);
        return mapper.toDTO(nomina);
    }

    // POST / SAVE
    @Transactional
    public NominaDTO generarNomina(Empleado empleado) {
        SueldoBase sueldoBase = sueldoBaseService.get(empleado.getCategoria());
        int baseSalarial = getBaseSalarial(empleado.getCategoria());
        Nomina nomina = Nomina.builder()
                .empleado(empleado)
                .baseSalarial(sueldoBase)
                .sueldo(calcularSueldo(baseSalarial, empleado.getAnyos()))
                .build();
        return save(nomina);
    }

    // PUT / UPDATE SUELDO BASE
    @Transactional
    public NominaDTO updateByCategoria(String dni, int newCategoria) {
        Nomina nomina = repository.findByEmpleado_Dni(dni).orElseThrow(EntityNotFoundException::new);
        SueldoBase sueldoBase = sueldoBaseService.get(newCategoria);

        nomina.setBaseSalarial(sueldoBase);
        nomina.setSueldo(calcularSueldo(sueldoBase.getBaseSalarial(), nomina.getEmpleado().getAnyos()));
        return save(nomina);
    }

    // PUT / UPDATE AÑOS
    @Transactional
    public NominaDTO updateByAnyos(String dni, int nuevosAnyos) {
        Nomina nomina = repository.findByEmpleado_Dni(dni).orElseThrow(EntityNotFoundException::new);
        nomina.setSueldo(calcularSueldo(nomina.getBaseSalarial().getBaseSalarial(), nuevosAnyos));
        nomina.getEmpleado().setAnyos(nuevosAnyos);
        return save(nomina);
    }

    // DELETE
    @Transactional
    public void deleteByEmpleado(String dni) {
        repository.deleteByEmpleado_Dni(dni);
    }
}
