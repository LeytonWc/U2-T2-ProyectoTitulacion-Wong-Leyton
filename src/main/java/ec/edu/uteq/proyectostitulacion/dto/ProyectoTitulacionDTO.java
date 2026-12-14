package ec.edu.uteq.proyectostitulacion.dto;

import ec.edu.uteq.proyectostitulacion.model.Modalidad;

import java.time.LocalDate;

/**
 * DTO de respuesta: lo que la API devuelve al cliente (incluye el código generado).
 */
public record ProyectoTitulacionDTO(
        Long id,
        String codigo,
        String titulo,
        String autor,
        String tutor,
        Modalidad modalidad,
        LocalDate fechaInicio,
        LocalDate fechaEntrega,
        Integer porcentajeAvance,
        Double calificacion,
        boolean estado
) {
}
