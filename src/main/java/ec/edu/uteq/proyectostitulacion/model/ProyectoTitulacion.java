package ec.edu.uteq.proyectostitulacion.model;

import jakarta.persistence.*;

import java.time.LocalDate;

/**
 * Entidad JPA que representa un proyecto de titulación.
 */
@Entity
@Table(name = "proyectos_titulacion")
public class ProyectoTitulacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 200)
    private String titulo;

    @Column(nullable = false, length = 100)
    private String autor;

    @Column(nullable = false, length = 100)
    private String tutor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Modalidad modalidad;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_entrega", nullable = false)
    private LocalDate fechaEntrega;

    @Column(name = "porcentaje_avance", nullable = false)
    private Integer porcentajeAvance;

    @Column
    private Double calificacion;

    @Column(nullable = false)
    private boolean estado = true;

    public ProyectoTitulacion() {
    }

    public Long getId() { return id; }
    public void setId(Long v) { id = v; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String v) { titulo = v; }
    public String getAutor() { return autor; }
    public void setAutor(String v) { autor = v; }
    public String getTutor() { return tutor; }
    public void setTutor(String v) { tutor = v; }
    public Modalidad getModalidad() { return modalidad; }
    public void setModalidad(Modalidad v) { modalidad = v; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate v) { fechaInicio = v; }
    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDate v) { fechaEntrega = v; }
    public Integer getPorcentajeAvance() { return porcentajeAvance; }
    public void setPorcentajeAvance(Integer v) { porcentajeAvance = v; }
    public Double getCalificacion() { return calificacion; }
    public void setCalificacion(Double v) { calificacion = v; }
    public boolean isEstado() { return estado; }
    public void setEstado(boolean v) { estado = v; }
}
