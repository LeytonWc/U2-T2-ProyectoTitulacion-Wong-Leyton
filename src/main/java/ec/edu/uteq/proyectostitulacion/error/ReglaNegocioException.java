package ec.edu.uteq.proyectostitulacion.error;

/** Incumplimiento de una regla de negocio que hace inválida la petición (HTTP 400). */
public class ReglaNegocioException extends RuntimeException {
    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}
