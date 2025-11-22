package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.dto.PaginaDeSolicitudesDTO;
import ar.utn.ba.vistas.dto.SolicitudDTO;
import ar.utn.ba.vistas.exceptions.NotFoundException;
import ar.utn.ba.vistas.services.ServicioAgregador;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/solicitudes")
//@RequiredArgsConstructor
public class SolicitudDeEliminacionController {

    private final ServicioAgregador servicioAgregador;

    @Autowired
    public SolicitudDeEliminacionController(ServicioAgregador servicioAgregador){
        this.servicioAgregador = servicioAgregador;
    }

    @GetMapping
    //@PreAuthorize("hasAnyRole('ADMIN','CONTRIBUYENTE')")
    public String listarSolicitudes(@RequestParam(defaultValue = "1") int pagina, Model model){

        PaginaDeSolicitudesDTO paginaDeSolicitudes = servicioAgregador.mostrarSolicitudesPaginadas(pagina);

        model.addAttribute("solicitudes", paginaDeSolicitudes.getSolicitudes());
        model.addAttribute("titulo", "Solicitudes de Eliminacion");
        model.addAttribute("currentPage", paginaDeSolicitudes.getPagina());
        model.addAttribute("totalPages", paginaDeSolicitudes.getTotalPaginas());


        //CREO USUARIO FAKE PARA TESTEO
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        "usuarioDev",
                        "passwordDummy",
                        List.of(new SimpleGrantedAuthority("ADMIN"))
                );
        SecurityContextHolder.getContext().setAuthentication(auth);

        return "solicitudDeEliminacion/mostrar_solicitudes";
    }

    @GetMapping("/{id}")
    //@PreAuthorize("hasAnyRole('ADMIN','CONTRIBUYENTE')")
    public String abrirSolicitud(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes){
        try{
            SolicitudDTO solicitud = servicioAgregador.pedirSolicitud(id);

            model.addAttribute("titulo", "Solicitudes de Eliminacion");
            model.addAttribute("solicitud",solicitud);


            //CREO USUARIO FAKE PARA TESTEO
            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(
                            "usuarioDev",
                            "passwordDummy",
                            List.of(new SimpleGrantedAuthority("ADMIN"))
                    );
            SecurityContextHolder.getContext().setAuthentication(auth);

            return "solicitudDeEliminacion/mostrar_solicitud";
        } catch (NotFoundException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            return "redirect:/404";
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/503";
        }
    }

    @PutMapping("/{id}/evaluar")
    //@PreAuthorize("hasAnyRole('ADMIN')")
    public String evaluarSolicitud(@PathVariable Long id, @RequestParam Boolean evaluacion, Authentication authentication , Model model) {

        SolicitudDTO solicitud= servicioAgregador.evaluarSolicitud(id, evaluacion, authentication.getName());

        model.addAttribute("titulo", "Solicitudes de Eliminacion");
        model.addAttribute("solicitud",solicitud);

        //CREO USUARIO FAKE PARA TESTEO
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        "usuarioDev",
                        "passwordDummy",
                        List.of(new SimpleGrantedAuthority("ADMIN"))
                );
        SecurityContextHolder.getContext().setAuthentication(auth);

        return "redirect:/solicitudes";
    }

    @GetMapping("/crear/{hechoId}")
    public String mostrarFormularioCreacion(@PathVariable("hechoId") String hechoId, Model model,
                                            @RequestParam(value = "idFuenteProxy", required = false) String idFuenteProxy,
                                            RedirectAttributes redirectAttributes) {
        model.addAttribute("hechoId", hechoId);
        if (idFuenteProxy != null) {
            model.addAttribute("idFuenteProxy", idFuenteProxy);
        }

        //CREO USUARIO FAKE PARA TESTEO
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        "usuarioDev",
                        "passwordDummy",
                        List.of(new SimpleGrantedAuthority("ADMIN"))
                );
        SecurityContextHolder.getContext().setAuthentication(auth);
        try{
            if(servicioAgregador.existeHecho(hechoId))
                return "solicitudDeEliminacion/crear_solicitud";
            else
                return "redirect:/404";
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/503";
        }
    }

    @PostMapping
    public String crearSolicitud(@RequestParam("hechoId") String hechoId,
                                 @RequestParam("justificacion") String justificacion,
                                 @RequestParam(value = "idFuenteProxy", required = false) String idFuenteProxy,
                                 RedirectAttributes redirectAttributes) {
        try{
            servicioAgregador.crearSolicitudDeEliminacion(hechoId, justificacion, idFuenteProxy);
            redirectAttributes.addFlashAttribute("solicitudEnviada", true);
            return "redirect:/solicitudes";
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/503";
        }
    }

}
