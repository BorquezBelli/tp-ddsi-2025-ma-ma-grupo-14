package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.models.PaginaColeccionesDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ar.utn.ba.vistas.services.ServicioAgregador;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/colecciones")
@RequiredArgsConstructor
public class ColeccionController {

    private final ServicioAgregador servicioAgregador;

    @GetMapping
    public String listarColecciones(@RequestParam(defaultValue = "1") int pagina, Model model) {
        PaginaColeccionesDTO paginaConColecciones = servicioAgregador.mostrarColeccionesPaginadas(pagina);

        model.addAttribute("colecciones", paginaConColecciones.getColecciones());
        model.addAttribute("titulo", "Colecciones");
        model.addAttribute("recurso", "colecciones");
        model.addAttribute("currentPage", paginaConColecciones.getPaginaActual());
        model.addAttribute("totalPages", paginaConColecciones.getTotalPaginas());

        return "coleccion/mostrar_colecciones";
    }

}
