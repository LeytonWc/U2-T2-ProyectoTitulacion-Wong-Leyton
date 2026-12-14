package ec.edu.uteq.proyectostitulacion.dto;

import ec.edu.uteq.proyectostitulacion.model.Modalidad;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

/**
 * DTO de entrada para PATCH (actualización parcial).
 * Todos los campos son opcionales: solo se modifican los que llegan con valor.
 * Las validaciones se aplican únicamente a los campos enviados (null se ignora).
 */
public record ProyectoTitulacionPatchRequest(
        @Size(min = 10, max = 200, message = "El título debe tener entre 10 y 200 caracteres")
        @Pattern(regexp = ".*\\S.*", message = "El título no puede estar en blanco")
        String titulo,

        @Size(max = 100, message = "El autor admite máximo 100 caracteres")
        @Pattern(regexp = ".*\\S.*", message = "El autor no puede estar en blanco")
        String autor,

        @Size(max = 100, message = "El tutor admite máximo 100 caracteres")
        @Pattern(regexp = ".*\\S.*", message = "El tutor no puede estar en blanco")
        String tutor,

        Modalidad modalidad,

        LocalDate fechaInicio,

        LocalDate fechaEntrega,

        @Min(value = 0, message = "El avance mínimo es 0")
        @Max(value = 100, message = "El avance máximo es 100")
        Integer porcentajeAvance,

        @DecimalMin(value = "0.0", message = "La calificación mínima es 0")
        @DecimalMax(value = "10.0", message = "La calificación máxima es 10")
        Double calificacion,

        Boolean estado
) {
}
