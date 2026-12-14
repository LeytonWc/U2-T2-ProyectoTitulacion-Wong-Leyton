package ec.edu.uteq.proyectostitulacion.repository;

import ec.edu.uteq.proyectostitulacion.model.Modalidad;
import ec.edu.uteq.proyectostitulacion.model.ProyectoTitulacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio Spring Data JPA: las consultas se derivan del nombre de cada método.
 */
@Repository
public interface ProyectoTitulacionRepository extends JpaRepository<ProyectoTitulacion, Long> {

    boolean existsByTituloIgnoreCase(String titulo);

    boolean existsByTituloIgnoreCaseAndIdNot(String titulo, Long id);

    List<ProyectoTitulacion> findByEstadoTrue();

    List<ProyectoTitulacion> findByTituloContainingIgnoreCase(String valor);

    List<ProyectoTitulacion> findByModalidad(Modalidad modalidad);
}
