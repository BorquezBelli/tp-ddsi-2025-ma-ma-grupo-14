package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.dto.EvaluacionDeSolicitudEdicionDTO;
import ar.utn.ba.vistas.dto.HechoDetalladoDTO;
import ar.utn.ba.vistas.dto.SolicitudModificacionDTO;
import ar.utn.ba.vistas.dto.SolicitudModificacionListadaDTO;
import ar.utn.ba.vistas.exceptions.NotFoundException;
import ar.utn.ba.vistas.services.ServicioAgregador;
import ar.utn.ba.vistas.services.ServicioDinamica;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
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

    @Autowired
    public SolicitudDeModificacionController(ServicioDinamica servicioDinamica){
        this.servicioDinamica = servicioDinamica;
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
            return "redirect:/solicitudesDeModificacion";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al evaluar la solicitud: " + e.getMessage());
            return "redirect:/solicitudesDeModificacion/" + id;
        }
    }
}