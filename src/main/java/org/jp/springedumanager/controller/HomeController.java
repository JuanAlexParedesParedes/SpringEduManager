package org.jp.springedumanager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String mostrarInicio() {
        // Retorna el nombre del archivo HTML sin la extensión
        return "index";
    }
}