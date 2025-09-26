package ar.utn.ba.vistas.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "landing";
    }

    @GetMapping("/informacion-legal")
    public String informacionLegal() {
        return "informacion_legal_privacidad";
    }

    @GetMapping("/crear-cuenta")
    public String home() {
        return "crear_cuenta";
    }

    @GetMapping("/iniciar-sesion")
    public String home() {
        return "login";
    }

    @GetMapping("/404")
    public String notFound(Model model) {
        model.addAttribute("titulo", "No encontrado");
        return "404";
    }
}
