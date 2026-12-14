package ec.edu.uteq.proyectostitulacion.component;

import org.springframework.stereotype.Component;

/**
 * Genera el código visible de cada proyecto a partir de su ID (1 -> PTI-0001).
 */
@Component
public class GeneradorCodigo {

    public String generar(Long id) {
        return String.format("PTI-%04d", id);
    }
}
