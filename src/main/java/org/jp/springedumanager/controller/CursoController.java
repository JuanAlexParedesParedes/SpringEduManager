package org.jp.springedumanager.controller;

import org.jp.springedumanager.model.Curso;
import org.jp.springedumanager.service.CursoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public String listarCursos(Model model) {
        model.addAttribute("listaCursos", cursoService.obtenerTodos());
        model.addAttribute("curso", new Curso());
        return "cursos";
    }

    @PostMapping
    public String guardarCurso(@ModelAttribute Curso curso) {
        cursoService.guardar(curso);
        return "redirect:/cursos";
    }

    @GetMapping("/editar/{id}")
    public String editarCurso(@PathVariable Long id, Model model) {
        model.addAttribute("curso", cursoService.obtenerPorId(id));
        model.addAttribute("listaCursos", cursoService.obtenerTodos());
        return "cursos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCurso(@PathVariable Long id) {
        cursoService.eliminar(id);
        return "redirect:/cursos";
    }
}