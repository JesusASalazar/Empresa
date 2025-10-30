package laboral.mvc.view.map;

import java.util.List;

/**
 * <p>
 * Interfaz genérica para mapear entre entidades y sus correspondientes DTOs.
 * Permite convertir objetos de la capa de dominio a objetos de transferencia
 * (DTO) y viceversa.
 * </p>
 *
 * @param <E>   Tipo de la entidad de dominio.
 * @param <DTO> Tipo del Data Transfer Object correspondiente.
 */
public interface LaboralMapper<E, DTO> {

    /**
     * Convierte una entidad a su DTO correspondiente.
     *
     * @param entity Entidad de dominio a convertir.
     * @return DTO correspondiente a la entidad.
     */
    DTO toDTO(E entity);

    /**
     * Convierte una lista de entidades a una lista de DTOs correspondientes.
     *
     * @param entities Lista de entidades a convertir.
     * @return Lista de DTOs correspondientes a las entidades.
     */
    List<DTO> toDTO(List<E> entities);

    /**
     * Convierte un DTO a su entidad correspondiente.
     *
     * @param dto DTO a convertir.
     * @return Entidad correspondiente al DTO.
     */
    E toEntity(DTO dto);

    /**
     * Convierte una lista de DTOs a una lista de entidades correspondientes.
     *
     * @param dtos Lista de DTOs a convertir.
     * @return Lista de entidades correspondientes a los DTOs.
     */
    List<E> toEntity(List<DTO> dtos);
}
