package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.services.SchedulersAsyncService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.concurrent.RejectedExecutionException;

@Slf4j
@Controller
@RequestMapping("/schedulers")
public class SchedulersController {

    private final SchedulersAsyncService asyncService;

    @Autowired
    public SchedulersController(SchedulersAsyncService asyncService) {
        this.asyncService = asyncService;
    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public String mostrarBotonesSchedulers() {
        return "forzar_schedulers";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/actualizarColecciones")
    public String forzarActualizacionDeColecciones() {
        try{
            asyncService.actualizarColecciones();
        }catch(RejectedExecutionException e){
            log.warn("Executor saturado, no se pudo actualizar las colecciones.");
        }
        return "redirect:/schedulers";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/actualizarConsensos")
    public String forzarActualizacionDeConsensos() {
        try{
            asyncService.actualizarConsensos();
        }catch(RejectedExecutionException e){
            log.warn("Executor saturado, no se pudo actualizar consensos");
        }
        return "redirect:/schedulers";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/actualizarHechos")
    public String forzarActualizacionDeHechos() {
        try{
            asyncService.actualizarHechos();
        }catch(RejectedExecutionException e){
            log.warn("Executor saturado, no se pudo actualizar hechos");
        }
        return "redirect:/schedulers";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/realizarPreguntas")
    public String forzarRealizacionDePreguntas() {
        try{
            asyncService.realizarPreguntas();
        } catch(RejectedExecutionException e){
            log.warn("Executor saturado, no se pudo realizar las preguntas");
        }
        return "redirect:/schedulers";
    }

}
