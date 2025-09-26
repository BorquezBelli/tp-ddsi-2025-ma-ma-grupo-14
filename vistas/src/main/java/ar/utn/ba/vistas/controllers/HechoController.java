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
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/hechos")
@RequiredArgsConstructor
public class HechoController {

    private final ServicioAgregador servicioAgregador;

    @GetMapping("/hechos")
    public String listarHechos(
            @RequestParam(name = "categoria", required = false, defaultValue = "") String categoria,
            @RequestParam(name = "provincia", required = false, defaultValue = "") String provincia,
            @RequestParam(name = "municipio", required = false, defaultValue = "") String municipio,
            @RequestParam(name = "ciudad", required = false, defaultValue = "") String ciudad,
            @RequestParam(name = "fechaMinima", required = false) String fechaMinima,
            @RequestParam(name = "fechaMaxima", required = false) String fechaMaxima,
            @RequestParam(name = "fechaCargaMinima", required = false) String fechaCargaMinima,
            @RequestParam(name = "fechaCargaMaxima", required = false) String fechaCargaMaxima,
            @RequestParam(name = "origen", required = false, defaultValue = "") String origen,
            @RequestParam(name = "page", required = false, defaultValue = "0") int page,
            Model model) {

        //todo falta poner los query params al servicio agregador

        // Agregar los datos al modelo
        model.addAttribute("hechos", servicioAgregador.pedirHechos());
        model.addAttribute("titulo", "Hechos");
        model.addAttribute("categorias", servicioAgregador.pedirCategorias());
        model.addAttribute("provincias",servicioAgregador.pedirProvincias());
        model.addAttribute("municipios", servicioAgregador.pedirMunicipios());
        model.addAttribute("ciudades", servicioAgregador.pedirCiudades());
        model.addAttribute("origenes", servicioAgregador.pedirOrigenes());

        // Agregar los filtros seleccionados al modelo para mantenerlos en la vista
        model.addAttribute("filtroCategoria", categoria);
        model.addAttribute("filtroProvincia", provincia);
        model.addAttribute("filtroMunicipio", municipio);
        model.addAttribute("filtroCiudad", ciudad);
        model.addAttribute("filtroFechaMinima", fechaMinima);
        model.addAttribute("filtroFechaMaxima", fechaMaxima);
        model.addAttribute("filtroFechaCargaMinima", fechaCargaMinima);
        model.addAttribute("filtroFechaCargaMaxima", fechaCargaMaxima);
        model.addAttribute("filtroOrigen", origen);
        model.addAttribute("filtroPage", page);

        return "hecho/mostrar_hechos";
    }

    @GetMapping
    public String listarColecciones(Model model) {
        List<ColeccionListadaDTO> colecciones = servicioAgregador.listarColecciones();
        model.addAttribute("colecciones", colecciones);
        model.addAttribute("titulo", "Colecciones");
        return "coleccion/mostrar_colecciones";
    }
}
