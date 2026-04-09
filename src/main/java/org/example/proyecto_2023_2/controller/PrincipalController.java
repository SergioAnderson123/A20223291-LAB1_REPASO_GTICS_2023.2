package org.example.proyecto_2023_2.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PrincipalController {

    @GetMapping("/principal")
    public String paginaPrincipal() {
        return "principal"; // Esto buscará el archivo principal.html en templates
    }
}
