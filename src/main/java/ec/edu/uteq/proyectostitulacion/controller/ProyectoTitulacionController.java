package ec.edu.uteq.proyectostitulacion.controller;

import ec.edu.uteq.proyectostitulacion.dto.ProyectoTitulacionDTO;
import ec.edu.uteq.proyectostitulacion.dto.ProyectoTitulacionPatchRequest;
import ec.edu.uteq.proyectostitulacion.dto.ProyectoTitulacionRequest;
import ec.edu.uteq.proyectostitulacion.service.ProyectoTitulacionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * Controlador REST del recurso Proyecto de titulación.
 */
@RestController
@RequestMapping("/api/proyectos-titulacion")
public class ProyectoTitulacionController {

    private final ProyectoTitulacionService service;

    public ProyectoTitulacionController(ProyectoTitulacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProyectoTitulacionDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ProyectoTitulacionDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<ProyectoTitulacionDTO> crear(@Valid @RequestBody ProyectoTitulacionRequest req) {
        ProyectoTitulacionDTO creado = service.crear(req);
        return ResponseEntity.created(URI.create("/api/proyectos-titulacion/" + creado.id())).body(creado);
    }

    @PutMapping("/{id}")
    public ProyectoTitulacionDTO actualizar(@PathVariable Long id, @Valid @RequestBody ProyectoTitulacionRequest req) {
        return service.actualizar(id, req);
    }

    @PatchMapping("/{id}")
    public ProyectoTitulacionDTO actualizarParcial(@PathVariable Long id,
                                                   @Valid @RequestBody ProyectoTitulacionPatchRequest req) {
        return service.actualizarParcial(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/activos")
    public List<ProyectoTitulacionDTO> activos() {
        return service.activos();
    }

    @GetMapping("/total")
    public long total() {
        return service.total();
    }

    @GetMapping("/buscar")
    public List<ProyectoTitulacionDTO> buscarPorTitulo(@RequestParam String valor) {
        return service.buscarPorTitulo(valor);
    }

    @GetMapping("/filtrar")
    public List<ProyectoTitulacionDTO> filtrarPorModalidad(@RequestParam String criterio) {
        return service.filtrarPorModalidad(criterio);
    }
}
