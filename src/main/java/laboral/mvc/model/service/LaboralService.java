package laboral.mvc.model.service;

import laboral.mvc.view.map.LaboralMapper;
import laboral.rules.exceptions.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** <p>
 * Esta clase permite definir métodos comunes a todos los servicios, como guardar,
 * eliminar o buscar entidades, sin necesidad de repetir código en cada service concreto.
 * Utiliza genéricos para indicar el tipo de repositorio, entidad, ID, DTO y Mapper.
 * </p>
 *
 * @param <R>   Repositorio que extiende de {@link JpaRepository} para la entidad <E>.
 * @param <E>   Tipo de entidad manejada por el servicio.
 * @param <ID>  Tipo del identificador de la entidad.
 * @param <DTO> Tipo del DTO correspondiente a la entidad.
 * @param <MAP> Tipo del mapper concreto que implementa {@link LaboralMapper<E, DTO>}.
 */
@AllArgsConstructor
public abstract class LaboralService<
        R extends JpaRepository<E, ID>,
        E,
        ID,
        DTO,
        MAP extends LaboralMapper<E, DTO>
> {
    protected final R repository;
    protected final MAP mapper;

    public List<DTO> getAll() {
        return mapper.toDTO(repository.findAll());
    }

    public DTO findById(ID id) {
        E entity = repository.findById(id).orElseThrow(EntityNotFoundException::new);
        return mapper.toDTO(entity);
    }

    public Long count() {
        return repository.count();
    }

    @Transactional
    public List<DTO> saveAll(List<E> entities) {
        return mapper.toDTO(repository.saveAll(entities));
    }

    @Transactional
    public DTO save(E entity) {
        return mapper.toDTO(repository.save(entity));
    }

    public void deleteAll(List<E> entities) {
        repository.deleteAll(entities);
    }

    public void delete(E entity) {
        repository.delete(entity);
    }

}
