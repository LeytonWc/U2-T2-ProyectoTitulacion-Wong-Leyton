package ec.edu.uteq.proyectostitulacion.service;

import ec.edu.uteq.proyectostitulacion.component.GeneradorCodigo;
import ec.edu.uteq.proyectostitulacion.dto.ProyectoTitulacionDTO;
import ec.edu.uteq.proyectostitulacion.dto.ProyectoTitulacionPatchRequest;
import ec.edu.uteq.proyectostitulacion.dto.ProyectoTitulacionRequest;
import ec.edu.uteq.proyectostitulacion.error.ProyectoNoEncontradoException;
import ec.edu.uteq.proyectostitulacion.error.ReglaNegocioException;
import ec.edu.uteq.proyectostitulacion.error.TituloDuplicadoException;
import ec.edu.uteq.proyectostitulacion.model.Modalidad;
import ec.edu.uteq.proyectostitulacion.model.ProyectoTitulacion;
import ec.edu.uteq.proyectostitulacion.repository.ProyectoTitulacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Lógica de negocio del recurso Proyecto de titulación.
 *
 * Reglas de negocio:
 *  1. El título es único (409 Conflict).
 *  2. La fecha de entrega debe ser posterior a la fecha de inicio (400 Bad Request).
 *  3. Solo se registra calificación cuando el avance es 100 % (400 Bad Request).
 */
@Service
@Transactional
public class ProyectoTitulacionService {

    private final ProyectoTitulacionRepository repository;
    private final GeneradorCodigo generador;

    public ProyectoTitulacionService(ProyectoTitulacionRepository repository, GeneradorCodigo generador) {
        this.repository = repository;
        this.generador = generador;
    }

    @Transactional(readOnly = true)
    public List<ProyectoTitulacionDTO> listar() {
        return repository.findAll().stream().map(this::dto).toList();
    }

    @Transactional(readOnly = true)
    public ProyectoTitulacionDTO buscar(Long id) {
        return dto(obtener(id));
    }

    public ProyectoTitulacionDTO crear(ProyectoTitulacionRequest req) {
        if (repository.existsByTituloIgnoreCase(req.titulo().trim())) {
            throw new TituloDuplicadoException(req.titulo().trim());
        }
        ProyectoTitulacion p = new ProyectoTitulacion();
        copiar(p, req);
        p.setEstado(req.estado() == null || req.estado());
        validarReglas(p);
        return dto(repository.save(p));
    }

    /** PUT: reemplaza todos los atributos del proyecto. */
    public ProyectoTitulacionDTO actualizar(Long id, ProyectoTitulacionRequest req) {
        ProyectoTitulacion p = obtener(id);
        verificarTituloUnico(req.titulo().trim(), id);
        copiar(p, req);
        if (req.estado() != null) p.setEstado(req.estado());
        validarReglas(p);
        return dto(repository.save(p));
    }

    /** PATCH: modifica solo los atributos enviados y conserva los demás. */
    public ProyectoTitulacionDTO actualizarParcial(Long id, ProyectoTitulacionPatchRequest req) {
        ProyectoTitulacion p = obtener(id);
        if (req.titulo() != null) {
            verificarTituloUnico(req.titulo().trim(), id);
            p.setTitulo(req.titulo().trim());
        }
        if (req.autor() != null) p.setAutor(req.autor().trim());
        if (req.tutor() != null) p.setTutor(req.tutor().trim());
        if (req.modalidad() != null) p.setModalidad(req.modalidad());
        if (req.fechaInicio() != null) p.setFechaInicio(req.fechaInicio());
        if (req.fechaEntrega() != null) p.setFechaEntrega(req.fechaEntrega());
        if (req.porcentajeAvance() != null) p.setPorcentajeAvance(req.porcentajeAvance());
        if (req.calificacion() != null) p.setCalificacion(req.calificacion());
        if (req.estado() != null) p.setEstado(req.estado());
        validarReglas(p);
        return dto(repository.save(p));
    }

    public void eliminar(Long id) {
        repository.delete(obtener(id));
    }

    @Transactional(readOnly = true)
    public List<ProyectoTitulacionDTO> activos() {
        return repository.findByEstadoTrue().stream().map(this::dto).toList();
    }

    @Transactional(readOnly = true)
    public long total() {
        return repository.count();
    }

    /** Búsqueda por título (coincidencia parcial, sin distinguir mayúsculas). */
    @Transactional(readOnly = true)
    public List<ProyectoTitulacionDTO> buscarPorTitulo(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new ReglaNegocioException("El parámetro 'valor' no puede estar vacío");
        }
        return repository.findByTituloContainingIgnoreCase(valor.trim()).stream().map(this::dto).toList();
    }

    /** Filtro por modalidad de titulación. */
    @Transactional(readOnly = true)
    public List<ProyectoTitulacionDTO> filtrarPorModalidad(String criterio) {
        Modalidad modalidad;
        try {
            modalidad = Modalidad.valueOf(criterio.trim().toUpperCase().replace(' ', '_'));
        } catch (IllegalArgumentException ex) {
            throw new ReglaNegocioException("Modalidad no válida: '" + criterio
                    + "'. Use PROYECTO_INTEGRADOR, ARTICULO_ACADEMICO o EXAMEN_COMPLEXIVO");
        }
        return repository.findByModalidad(modalidad).stream().map(this::dto).toList();
    }

    // ----------------------------------------------------------------- privados

    private ProyectoTitulacion obtener(Long id) {
        return repository.findById(id).orElseThrow(() -> new ProyectoNoEncontradoException(id));
    }

    private void verificarTituloUnico(String titulo, Long id) {
        if (repository.existsByTituloIgnoreCaseAndIdNot(titulo, id)) {
            throw new TituloDuplicadoException(titulo);
        }
    }

    private void validarReglas(ProyectoTitulacion p) {
        if (!p.getFechaEntrega().isAfter(p.getFechaInicio())) {
            throw new ReglaNegocioException("La fecha de entrega debe ser posterior a la fecha de inicio");
        }
        if (p.getCalificacion() != null && p.getPorcentajeAvance() < 100) {
            throw new ReglaNegocioException("Solo se puede registrar la calificación cuando el avance es del 100 %");
        }
    }

    private void copiar(ProyectoTitulacion p, ProyectoTitulacionRequest r) {
        p.setTitulo(r.titulo().trim());
        p.setAutor(r.autor().trim());
        p.setTutor(r.tutor().trim());
        p.setModalidad(r.modalidad());
        p.setFechaInicio(r.fechaInicio());
        p.setFechaEntrega(r.fechaEntrega());
        p.setPorcentajeAvance(r.porcentajeAvance());
        p.setCalificacion(r.calificacion());
    }

    private ProyectoTitulacionDTO dto(ProyectoTitulacion p) {
        return new ProyectoTitulacionDTO(p.getId(), generador.generar(p.getId()), p.getTitulo(), p.getAutor(),
                p.getTutor(), p.getModalidad(), p.getFechaInicio(), p.getFechaEntrega(), p.getPorcentajeAvance(),
                p.getCalificacion(), p.isEstado());
    }
}
