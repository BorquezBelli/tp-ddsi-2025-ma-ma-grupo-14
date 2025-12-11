package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.dto.SolicitudModificacionDTO;
import ar.utn.ba.vistas.dto.SolicitudModificacionListadaDTO;
import ar.utn.ba.vistas.exceptions.NotFoundException;
import ar.utn.ba.vistas.services.ServicioAgregador;
import ar.utn.ba.vistas.services.ServicioDinamica;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/solicitudesDeModificacion")
//@RequiredArgsConstructor
public class SolicitudDeModificacionController {

    private final ServicioDinamica servicioDinamica;
    private final ServicioAgregador servicioAgregador;

    @Autowired
    public SolicitudDeModificacionController(ServicioDinamica servicioDinamica, ServicioAgregador servicioAgregador){
        this.servicioDinamica = servicioDinamica;
        this.servicioAgregador = servicioAgregador;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String listarSolicitudes(@RequestParam(defaultValue = "1") int pagina, Model model){

        List<SolicitudModificacionListadaDTO> solicitudes = null;//servicioDinamica.pedirSolicitudesEdicion();
        //TODO service

        model.addAttribute("solicitudes", solicitudes);
        model.addAttribute("titulo", "Solicitudes de Modificacion");

        return "solicitudDeModificacion/listar_solicitudes_modificacion";
        //TODO vista
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String abrirSolicitud(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes){
        try{
            SolicitudModificacionDTO solicitud = null;//servicioDinamica.pedirSolicitudModificacion(id);
            //TODO parte del service

            model.addAttribute("titulo", "Solicitudes de Modificacion");
            model.addAttribute("solicitud",solicitud);

            return "solicitudDeModificacion/mostrar_solicitud_modificacion";
            //TODO vista
        } catch (NotFoundException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            return "redirect:/404";
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/503";
        }
    }

    @PutMapping("/{id}/evaluar")
    @PreAuthorize("hasRole('ADMIN')")
    public String evaluarSolicitud(@PathVariable Long id, @RequestParam Boolean evaluacion, Authentication authentication , Model model) {

        if(evaluacion){
            //TODO
            return "true";
        }
        else{
            //TODO
            return "false";
        }
    }

    @GetMapping("/crear/{hechoId}")
    public String mostrarFormularioCreacion(@PathVariable("hechoId") String hechoId, Model model,
                                            RedirectAttributes redirectAttributes) {
        model.addAttribute("hechoId", hechoId);

        try{
            if(servicioAgregador.existeHecho(hechoId))
                //TODO vista, incorporar lo de cargarHecho a esta
                return "solicitudDeModificacion/crear_solicitud_modificacion";
            else
                return "redirect:/404";
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/503";
        }
    }

/*
    @PostMapping
    public String crearSolicitud(//parametros,
                                RedirectAttributes redirectAttributes) {
        try{
            //TODO enviar creacion de solicitud de modificacion
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/503";
        }
    }*/
}