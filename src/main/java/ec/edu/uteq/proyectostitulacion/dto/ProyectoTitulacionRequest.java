package ec.edu.uteq.proyectostitulacion.dto;

import ec.edu.uteq.proyectostitulacion.model.Modalidad;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

/**
 * DTO de entrada para POST (crear) y PUT (actualización completa).
 * Todos los campos son obligatorios, excepto calificacion y estado.
 */
public record ProyectoTitulacionRequest(
        @NotBlank(message = "El título es obligatorio")
        @Size(min = 10, max = 200, message = "El título debe tener entre 10 y 200 caracteres")
        String titulo,

        @NotBlank(message = "El autor es obligatorio")
        @Size(max = 100, message = "El autor admite máximo 100 caracteres")
        String autor,

        @NotBlank(message = "El tutor es obligatorio")
        @Size(max = 100, message = "El tutor admite máximo 100 caracteres")
        String tutor,

        @NotNull(message = "La modalidad es obligatoria")
        Modalidad modalidad,

        @NotNull(message = "La fecha de inicio es obligatoria")
        LocalDate fechaInicio,

        @NotNull(message = "La fecha de entrega es obligatoria")
        LocalDate fechaEntrega,

        @NotNull(message = "El porcentaje de avance es obligatorio")
        @Min(value = 0, message = "El avance mínimo es 0")
        @Max(value = 100, message = "El avance máximo es 100")
        Integer porcentajeAvance,

        @DecimalMin(value = "0.0", message = "La calificación mínima es 0")
        @DecimalMax(value = "10.0", message = "La calificación máxima es 10")
        Double calificacion,

        Boolean estado
) {
}
