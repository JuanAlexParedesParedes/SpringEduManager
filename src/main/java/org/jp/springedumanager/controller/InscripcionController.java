package org.jp.springedumanager.controller;

import org.jp.springedumanager.model.Inscripcion;
import org.jp.springedumanager.service.CursoService;
import org.jp.springedumanager.service.EstudianteService;
import org.jp.springedumanager.service.InscripcionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/inscripciones")
public class InscripcionController {

    private final InscripcionService inscripcionService;
    private final EstudianteService estudianteService;
    private final CursoService cursoService;

    public InscripcionController(InscripcionService inscripcionService, EstudianteService estudianteService, CursoService cursoService) {
        this.inscripcionService = inscripcionService;
        this.estudianteService = estudianteService;
        this.cursoService = cursoService;
    }

    @GetMapping
    public String listarInscripciones(Model model) {
        model.addAttribute("listaInscripciones", inscripcionService.obtenerTodas());
        model.addAttribute("inscripcion", new Inscripcion());
        model.addAttribute("listaEstudiantes", estudianteService.obtenerTodos());
        model.addAttribute("listaCursos", cursoService.obtenerTodos());
        return "inscripciones";
    }

    @GetMapping("/mis-notas")
    public String verMisNotas(Model model, Principal principal) {
        String username = principal.getName();

        List<Inscripcion> misInscripciones = inscripcionService.obtenerTodas().stream()
                .filter(i -> i.getEstudiante() != null && i.getEstudiante().getEmail().equals(username))
                .toList();

        double promedio = misInscripciones.stream()
                .filter(i -> i.getCalificacion() != null)
                .mapToDouble(Inscripcion::getCalificacion)
                .average()
                .orElse(0.0);

        model.addAttribute("misInscripciones", misInscripciones);
        model.addAttribute("promedioGeneral", Math.round(promedio * 100.0) / 100.0);
        return "mis-notas";
    }

    @PostMapping
    public String guardarInscripcion(@ModelAttribute Inscripcion inscripcion, Model model) {
        boolean guardadoExitoso = inscripcionService.guardar(inscripcion);

        if (!guardadoExitoso) {
            model.addAttribute("error", "El estudiante ya se encuentra inscrito en este curso.");
            model.addAttribute("listaInscripciones", inscripcionService.obtenerTodas());
            model.addAttribute("inscripcion", inscripcion);
            model.addAttribute("listaEstudiantes", estudianteService.obtenerTodos());
            model.addAttribute("listaCursos", cursoService.obtenerTodos());
            return "inscripciones";
        }

        return "redirect:/inscripciones";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarInscripcion(@PathVariable Long id) {
        inscripcionService.eliminar(id);
        return "redirect:/inscripciones";
    }
}