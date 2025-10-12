package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.dto.PaginaDeSolicitudesDTO;
import ar.utn.ba.vistas.dto.SolicitudDTO;
import ar.utn.ba.vistas.services.ServicioAgregador;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/solicitudes")
@RequiredArgsConstructor
public class SolicitudDeEliminacionController {

    @Autowired
    private final ServicioAgregador servicioAgregador;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','CONTRIBUYENTE')")
    public String listarSolicitudes(@RequestParam(defaultValue = "1") int pagina, Model model){

        PaginaDeSolicitudesDTO paginaDeSolicitudes = servicioAgregador.mostrarSolicitudesPaginadas(pagina);

        model.addAttribute("solicitudes", paginaDeSolicitudes.getSolicitudes());
        model.addAttribute("titulo", "Solicitudes de Eliminacion");
        model.addAttribute("currentPage", paginaDeSolicitudes.getPagina());
        model.addAttribute("totalPages", paginaDeSolicitudes.getTotalPaginas());

        return "solicitudDeEliminacion/mostrar_solicitudes";
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','CONTRIBUYENTE')")
    public String abrirSolicitud(@PathVariable Long id, Model model){
        SolicitudDTO solicitud = servicioAgregador.pedirSolicitud(id);

        model.addAttribute("titulo", "Solicitudes de Eliminacion");
        model.addAttribute("solicitud",solicitud);

        return "solicitudDeEliminacion/mostrar_solicitud";
    }

    @PutMapping("/{id}/evaluar")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public String evaluarSolicitud(@PathVariable Long id, @RequestParam Boolean evaluacion, Authentication authentication , Model model) {

        SolicitudDTO solicitud= servicioAgregador.evaluarSolicitud(id, evaluacion, authentication.getName());

        model.addAttribute("titulo", "Solicitudes de Eliminacion");
        model.addAttribute("solicitud",solicitud);
        return "redirect:/solicitudes";
    }

    @GetMapping("/crear/{hechoId}")
    public String mostrarFormularioCreacion(@PathVariable("hechoId") Long hechoId, Model model) {
        model.addAttribute("hechoId", hechoId);
        return "solicitudDeEliminacion/crear_solicitud";
    }

    @PostMapping
    public String crearSolicitud(@RequestParam("hechoId") String hechoId,
                                 @RequestParam("justificacion") String justificacion) {

        servicioAgregador.crearSolicitudDeEliminacion(hechoId, justificacion);

        return "redirect:/solicitudes";
    }

}
