package ec.edu.uteq.proyectostitulacion.error;

/** Regla de negocio 1: el título del proyecto es único (HTTP 409). */
public class TituloDuplicadoException extends RuntimeException {
    public TituloDuplicadoException(String titulo) {
        super("Ya existe un proyecto de titulación con el título: " + titulo);
    }
}
