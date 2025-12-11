package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.dto.EvaluacionDeSolicitudEdicionDTO;
import ar.utn.ba.vistas.dto.SolicitudModificacionDTO;
import ar.utn.ba.vistas.dto.SolicitudModificacionListadaDTO;
import ar.utn.ba.vistas.exceptions.NotFoundException;
import ar.utn.ba.vistas.services.ServicioAgregador;
import ar.utn.ba.vistas.services.ServicioDinamica;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/solicitudesDeModificacion")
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

        List<SolicitudModificacionListadaDTO> solicitudes = servicioDinamica.pedirSolicitudesEdicion();

        model.addAttribute("solicitudes", solicitudes);
        model.addAttribute("titulo", "Solicitudes de Modificacion");

        return "solicitudDeModificacion/listar_solicitudes_modificacion";
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String abrirSolicitud(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes){
        try{
            SolicitudModificacionDTO solicitud = servicioDinamica.pedirSolicitudModificacion(id);
            String admin = SecurityContextHolder.getContext().getAuthentication().getName();

            model.addAttribute("titulo", "Solicitudes de Modificacion");
            model.addAttribute("solicitud",solicitud);
            model.addAttribute("admin", admin);

            return "solicitudDeModificacion/mostrar_solicitud_modificacion";

        } catch (NotFoundException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            return "redirect:/404";
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/503";
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/evaluar")
    public String evaluarSolicitud(
            @PathVariable Long id,
            @RequestParam Boolean evaluacion,
            @RequestParam String admin,
            @RequestParam(required = false) String consideraciones,
            RedirectAttributes redirectAttributes) {

        try {
            EvaluacionDeSolicitudEdicionDTO evaluacionDTO = new EvaluacionDeSolicitudEdicionDTO();
            evaluacionDTO.setAdmin(admin);
            evaluacionDTO.setEvaluacion(evaluacion);
            evaluacionDTO.setConsideraciones(consideraciones);

            servicioDinamica.evaluar(id, evaluacionDTO);

            redirectAttributes.addFlashAttribute("mensaje", "Solicitud evaluada correctamente.");
            return "redirect:/hechos/" + id;

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al evaluar la solicitud: " + e.getMessage());
            return "redirect:/solicitudesDeModificacion/" + id;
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