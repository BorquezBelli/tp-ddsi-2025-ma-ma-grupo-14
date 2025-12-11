package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.dto.PaginaDeSolicitudesEliminacionDTO;
import ar.utn.ba.vistas.dto.SolicitudEliminacionDTO;
import ar.utn.ba.vistas.exceptions.NotFoundException;
import ar.utn.ba.vistas.services.ServicioAgregador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/solicitudesDeEliminacion")
//@RequiredArgsConstructor
public class SolicitudDeEliminacionController {

    private final ServicioAgregador servicioAgregador;

    @Autowired
    public SolicitudDeEliminacionController(ServicioAgregador servicioAgregador){
        this.servicioAgregador = servicioAgregador;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','CONTRIBUYENTE')")
    public String listarSolicitudes(@RequestParam(defaultValue = "1") int pagina, Model model){

        PaginaDeSolicitudesEliminacionDTO paginaDeSolicitudes = servicioAgregador.mostrarSolicitudesPaginadas(pagina);

        model.addAttribute("solicitudes", paginaDeSolicitudes.getSolicitudes());
        model.addAttribute("titulo", "Solicitudes de Eliminacion");
        model.addAttribute("currentPage", paginaDeSolicitudes.getPagina());
        model.addAttribute("totalPages", paginaDeSolicitudes.getTotalPaginas());


        return "solicitudDeEliminacion/listar_solicitudes_eliminacion";
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','CONTRIBUYENTE')")
    public String abrirSolicitud(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes){
        try{
            SolicitudEliminacionDTO solicitud = servicioAgregador.pedirSolicitud(id);

            model.addAttribute("titulo", "Solicitudes de Eliminacion");
            model.addAttribute("solicitud",solicitud);


            return "solicitudDeEliminacion/mostrar_solicitud_eliminacion";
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

        SolicitudEliminacionDTO solicitud = servicioAgregador.evaluarSolicitud(id, evaluacion, authentication.getName());

        model.addAttribute("titulo", "Solicitudes de Eliminacion");
        model.addAttribute("solicitud",solicitud);

        return "redirect:/solicitudesDeEliminacion/" + id;
    }

    @GetMapping("/crear/{hechoId}")
    public String mostrarFormularioCreacion(@PathVariable("hechoId") String hechoId, Model model,
                                            @RequestParam(value = "idFuenteProxy", required = false) String idFuenteProxy,
                                            RedirectAttributes redirectAttributes) {
        model.addAttribute("hechoId", hechoId);
        if (idFuenteProxy != null) {
            model.addAttribute("idFuenteProxy", idFuenteProxy);
        }

        try{
            if(servicioAgregador.existeHecho(hechoId))
                return "solicitudDeEliminacion/crear_solicitud_eliminacion";
            else
                return "redirect:/404";
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/503";
        }
    }

    @PostMapping
    public String crearSolicitud(@RequestParam("hechoId") String hechoId, Model model,
                                 @RequestParam("justificacion") String justificacion,
                                 @RequestParam(value = "idFuenteProxy", required = false) String idFuenteProxy,
                                 RedirectAttributes redirectAttributes) {
        try{
            servicioAgregador.crearSolicitudDeEliminacion(hechoId, justificacion, idFuenteProxy);
            redirectAttributes.addFlashAttribute("solicitudModificacionEnviada", false);
            redirectAttributes.addFlashAttribute("solicitudEliminacionEnviada", true);
            return "redirect:/hechos/"+hechoId;
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/503";
        }
    }

}
