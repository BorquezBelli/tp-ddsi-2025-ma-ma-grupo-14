package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.services.ServicioAgregador;
import ar.utn.ba.vistas.services.ServicioEstadistica;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/schedulers")
public class SchedulersController {

    private final ServicioAgregador servicioAgregador;
    private final ServicioEstadistica servicioEstadisticas;

    @Autowired
    public SchedulersController(ServicioAgregador servicioAgregador, ServicioEstadistica servicioEstadisticas) {
        this.servicioAgregador = servicioAgregador;
        this.servicioEstadisticas = servicioEstadisticas;
    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public String mostrarBotonesSchedulers() {
        return "forzar_schedulers";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/actualizarColecciones")
    public String forzarActualizacionDeColecciones() {
        servicioAgregador.forzarActualizacionColecciones();
        return "redirect:/schedulers";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/actualizarConsensos")
    public String forzarActualizacionDeConsensos() {
        servicioAgregador.forzarActualizacionConsensos();
        return "redirect:/schedulers";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/actualizarHechos")
    public String forzarActualizacionDeHechos() {
        servicioAgregador.forzarActualizacionHechos();
        return "redirect:/schedulers";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/realizarPreguntas")
    public String forzarRealizacionDePreguntas() {
        servicioEstadisticas.forzarRealizacionPreguntas();
        return "redirect:/schedulers";
    }

}
