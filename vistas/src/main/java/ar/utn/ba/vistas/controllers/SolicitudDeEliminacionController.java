package ar.utn.ba.vistas.controllers;

@Controller
@RequestMapping("/solicitudes")
@RequiredArgsConstructor
public class SolicitudDeEliminacionController {
    private final ServicioAgregador servicioAgregador;

    @GetMapping
    public String listarSolicitudes(@RequestParam(defaultValue = "1") int pagina, Model model){
        PaginaSolicitudesDTO paginaConSolicitudes = servicioAgregador.mostrarSolicitudesPaginadas(pagina);

        model.addAttribute("solicitudes", paginaConSolicitudes.getSolicitudes());
        model.addAttribute("titulo", "Solicitudes de Eliminacion");
        model.addAttribute("recurso", "solicitudes");
        model.addAttribute("currentPage", paginaConColecciones.getPaginaActual());
        model.addAttribute("totalPages", paginaConColecciones.getTotalPaginas());

        return "solicitudDeEliminacion/mostrar_solicitudes";
    }

    @GetMapping("/{id}")
    public String abrirSolicitud(@PathVariable Long id, Model model){
        SolicitudDTO solicitud = servicioAgregador.(id);

        model.addAttribute("titulo", "Solicitudes de Eliminacion");
        model.addAttribute("solicitud","solicitud");

        return "solicitudDeEliminacion/mostrar_solicitud";
    }
}