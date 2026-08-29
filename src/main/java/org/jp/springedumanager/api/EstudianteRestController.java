package org.jp.springedumanager.api;

import org.jp.springedumanager.model.Estudiante;
import org.jp.springedumanager.service.EstudianteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteRestController {

    private final EstudianteService estudianteService;

    public EstudianteRestController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    // Exponer la lista de estudiantes mediante una petición GET
    @GetMapping
    public List<Estudiante> listarTodos() {
        return estudianteService.obtenerTodos();
    }

    // Permitir registrar un estudiante desde un sistema externo mediante POST
    @PostMapping
    public ResponseEntity<Estudiante> crearEstudiante(@RequestBody Estudiante estudiante) {
        estudianteService.guardar(estudiante);
        return ResponseEntity.ok(estudiante);
    }
}