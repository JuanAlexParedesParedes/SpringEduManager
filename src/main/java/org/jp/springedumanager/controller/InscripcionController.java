package org.jp.springedumanager.controller;

import org.jp.springedumanager.model.Inscripcion;
import org.jp.springedumanager.service.CursoService;
import org.jp.springedumanager.service.EstudianteService;
import org.jp.springedumanager.service.InscripcionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    public String guardarInscripcion(@ModelAttribute Inscripcion inscripcion, Model model) {
        boolean guardadoExitoso = inscripcionService.guardar(inscripcion);

        if (!guardadoExitoso) {
            // Si retorna false, recargamos los datos y enviamos un mensaje de error a la vista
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