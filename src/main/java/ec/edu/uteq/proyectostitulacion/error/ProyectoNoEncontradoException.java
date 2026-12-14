package ec.edu.uteq.proyectostitulacion.error;

/** Se lanza cuando no existe un proyecto con el ID solicitado (HTTP 404). */
public class ProyectoNoEncontradoException extends RuntimeException {
    public ProyectoNoEncontradoException(Long id) {
        super("Proyecto de titulación con ID " + id + " no encontrado");
    }
}
