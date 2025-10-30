package laboral.mvc.model.service;

import laboral.mvc.model.entities.Empleado;
import laboral.mvc.model.entities.Nomina;
import laboral.mvc.model.entities.SueldoBase;
import laboral.mvc.model.repository.EmpleadoRepository;
import laboral.mvc.model.repository.NominaRepository;
import laboral.mvc.model.repository.SueldoBaseRepository;
import laboral.mvc.view.dto.EmpleadoDTO;
import laboral.mvc.view.map.EmpleadoMapper;
import laboral.rules.exceptions.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmpleadoService extends LaboralService <
        EmpleadoRepository,
        Empleado,
        String, //DNI
        EmpleadoDTO,
        EmpleadoMapper
> {

    private final NominaService nominaService;

    @Autowired
    public EmpleadoService(
            EmpleadoRepository repository,
            NominaService nominaService,
            EmpleadoMapper empleadoMapper
    ) {
        super(repository, empleadoMapper);
        this.nominaService = nominaService;
    }

    //POST
    @Override
    @Transactional
    public EmpleadoDTO save(Empleado empleado) {
        Empleado saved = repository.save(empleado);
        nominaService.generarNomina(saved);
        return mapper.toDTO(saved);
    }

    //PUT
    @Transactional
    public EmpleadoDTO updateCategoria(String dni, Integer categoria) {
        Empleado empleado = repository.findById(dni)
                .orElseThrow(EntityNotFoundException::new);

        empleado.setCategoria(categoria);
        nominaService.updateByCategoria(dni, categoria);

        return save(empleado);
    }

    @Transactional
    public EmpleadoDTO updateAnyos(String dni, Integer anyos) {
        Empleado empleado = repository.findById(dni)
                .orElseThrow(EntityNotFoundException::new);

        empleado.setAnyos(anyos);
        nominaService.updateByAnyos(dni, anyos);

        return save(empleado);
    }

    @Transactional
    public EmpleadoDTO increaseAños(String dni) {
        Empleado empleado = repository.findById(dni)
                .orElseThrow(EntityNotFoundException::new);

        empleado.setAnyos(empleado.getAnyos() + 1);
        nominaService.updateByAnyos(dni, empleado.getAnyos());

        return save(empleado);
    }

    //DELETE
    @Transactional
    public void deleteByDni(String dni) {
        nominaService.deleteByEmpleado(dni);
        repository.deleteById(dni);
    }
}
