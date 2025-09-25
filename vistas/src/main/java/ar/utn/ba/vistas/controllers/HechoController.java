package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.dto.ColeccionListadaDTO;
import ar.utn.ba.vistas.dto.HechoListadoDTO;
import ar.utn.ba.vistas.dto.ListadoDeHechosYFiltrosDTO;
import ar.utn.ba.vistas.services.ServicioAgregador;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/hechos")
@RequiredArgsConstructor
public class HechoController {

    private final ServicioAgregador servicioAgregador;

    @GetMapping
    public String listarHechos(Model model) {

        ListadoDeHechosYFiltrosDTO listadoDeHechosYFiltrosDTO = servicioAgregador.pedirHechosYFiltros();

        model.addAttribute("hechos", listadoDeHechosYFiltrosDTO.getHechos());
        model.addAttribute("titulo", "Hechos");
        model.addAttribute("recurso","hechos");
        model.addAttribute("categorias",listadoDeHechosYFiltrosDTO.getCategorias());
        model.addAttribute("provincias",listadoDeHechosYFiltrosDTO.getProvincias());
        model.addAttribute("municipios",listadoDeHechosYFiltrosDTO.getMunicipios());
        model.addAttribute("ciudades",listadoDeHechosYFiltrosDTO.getCiudades());

        return "coleccion/mostrar_hechos";

    }

    @GetMapping
    public String listarColecciones(Model model) {
        List<ColeccionListadaDTO> colecciones = servicioAgregador.listarColecciones();
        model.addAttribute("colecciones", colecciones);
        model.addAttribute("titulo", "Colecciones");
        return "coleccion/mostrar_colecciones";
    }
}
