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
        model.addAttribute("currentPage", paginaConColecciones.getPaginaActual());
        model.addAttribute("totalPages", paginaConColecciones.getTotalPaginas());

        return "solicitudDeEliminacion/mostrar_solicitudes";
    }

    @GetMapping("/{id}")
    public String abrirSolicitud(@PathVariable Long id, Model model){
        SolicitudDTO solicitud = servicioAgregador.buscarSolicitud(id);

        model.addAttribute("titulo", "Solicitudes de Eliminacion");
        model.addAttribute("solicitud","solicitud");

        return "solicitudDeEliminacion/mostrar_solicitud";
    }

    @PutMapping("/{id}/evaluar")
    public String evaluarSolicitud(@PathVariable Long id, @RequestParam Boolean evaluacion, Model model) {
        servicioAgregador.evaluarSolicitud(id, evaluacion);
        return "redirect:/solicitudDeEliminacion/mostrar_solicitudes";
    }
}