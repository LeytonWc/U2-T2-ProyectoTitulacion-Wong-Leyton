package ec.edu.uteq.proyectostitulacion.component;

import ec.edu.uteq.proyectostitulacion.model.Modalidad;
import ec.edu.uteq.proyectostitulacion.model.ProyectoTitulacion;
import ec.edu.uteq.proyectostitulacion.repository.ProyectoTitulacionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Registra diez proyectos ficticios al iniciar la aplicación (solo si la tabla está vacía).
 */
@Component
public class CargaDatosIniciales implements CommandLineRunner {

    private final ProyectoTitulacionRepository repository;

    public CargaDatosIniciales(ProyectoTitulacionRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) return;
        guardar("Sistema web para la gestión de turnos en centros de salud rurales", "Andrea Paola Cedeño Ruiz", "Ing. Marcos Villacís", Modalidad.PROYECTO_INTEGRADOR, "2026-04-06", "2026-09-30", 100, 9.2, true);
        guardar("Aplicación móvil para el control de asistencia estudiantil con códigos QR", "Luis Fernando Mora Pinto", "Ing. Carla Benítez", Modalidad.PROYECTO_INTEGRADOR, "2026-04-13", "2026-10-15", 85, null, true);
        guardar("Análisis comparativo de frameworks backend para microservicios", "Daniela Sofía Ortega Lara", "PhD. Ricardo Salazar", Modalidad.ARTICULO_ACADEMICO, "2026-05-04", "2026-11-20", 60, null, true);
        guardar("Modelo predictivo de deserción estudiantil con aprendizaje automático", "Kevin Andrés Zambrano León", "PhD. Ricardo Salazar", Modalidad.ARTICULO_ACADEMICO, "2026-03-02", "2026-08-28", 100, 8.7, true);
        guardar("Evaluación de conocimientos en ingeniería de software", "María José Vera Castro", "Ing. Patricia Andrade", Modalidad.EXAMEN_COMPLEXIVO, "2026-06-01", "2026-07-31", 100, 7.8, false);
        guardar("Plataforma de comercio electrónico para emprendimientos agrícolas", "Jorge Luis Paredes Mendoza", "Ing. Marcos Villacís", Modalidad.PROYECTO_INTEGRADOR, "2026-05-18", "2026-12-18", 40, null, true);
        guardar("Impacto de la computación en la nube en las pymes de la región", "Valeria Estefanía Rojas Ibarra", "Ing. Carla Benítez", Modalidad.ARTICULO_ACADEMICO, "2026-02-09", "2026-07-10", 100, 9.5, false);
        guardar("Sistema de inventario con lectura RFID para bodegas universitarias", "Bryan Josué Alvarado Suárez", "Ing. Fernando Quiroz", Modalidad.PROYECTO_INTEGRADOR, "2026-06-15", "2027-01-29", 25, null, true);
        guardar("Evaluación de conocimientos en redes y telecomunicaciones", "Camila Alejandra Torres Vélez", "Ing. Patricia Andrade", Modalidad.EXAMEN_COMPLEXIVO, "2026-08-03", "2026-09-25", 70, null, true);
        guardar("Chatbot académico para la atención de consultas de matrícula", "Diego Sebastián Molina Arias", "Ing. Fernando Quiroz", Modalidad.PROYECTO_INTEGRADOR, "2026-07-06", "2027-02-26", 15, null, true);
    }

    private void guardar(String titulo, String autor, String tutor, Modalidad modalidad, String inicio,
                         String entrega, int avance, Double calificacion, boolean estado) {
        ProyectoTitulacion p = new ProyectoTitulacion();
        p.setTitulo(titulo);
        p.setAutor(autor);
        p.setTutor(tutor);
        p.setModalidad(modalidad);
        p.setFechaInicio(LocalDate.parse(inicio));
        p.setFechaEntrega(LocalDate.parse(entrega));
        p.setPorcentajeAvance(avance);
        p.setCalificacion(calificacion);
        p.setEstado(estado);
        repository.save(p);
    }
}
