package org.jp.springedumanager.controller;

import org.jp.springedumanager.model.Estudiante;
import org.jp.springedumanager.service.EstudianteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/estudiantes")

public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    // Muestra la vista con la lista y el formulario
    @GetMapping
    public String listarEstudiantes(Model model) {
        model.addAttribute("listaEstudiantes", estudianteService.obtenerTodos());
        model.addAttribute("estudiante", new Estudiante()); // Objeto vacío para el formulario
        return "estudiantes"; // Retorna al archivo estudiantes.html
    }

    // Guarda los datos y recarga la página
    @PostMapping
    public String guardarEstudiante(@ModelAttribute Estudiante estudiante) {
        estudianteService.guardar(estudiante);
        return "redirect:/estudiantes";
    }

}
