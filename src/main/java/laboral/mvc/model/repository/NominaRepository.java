package laboral.mvc.model.repository;

import laboral.mvc.model.entities.Nomina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NominaRepository extends JpaRepository<Nomina, Long> {

    Optional<Nomina> findByEmpleado_Dni(String dni);
    void deleteByEmpleado_Dni(String dni);
}
