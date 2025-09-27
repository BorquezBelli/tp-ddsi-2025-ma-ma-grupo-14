package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.controllers.auxiliares.FiltrosHechosAux;
import ar.utn.ba.vistas.models.ColeccionNavegadaDTO;
import ar.utn.ba.vistas.models.PaginaColeccionesDTO;
import ar.utn.ba.vistas.models.PaginaDeHechos;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

    @GetMapping("/navegar/{id}")
    public String navegarColeccion(
            @PathVariable String id,
            @RequestParam(required = false) Long idFuenteProxy,
            @RequestParam(required = false, defaultValue = "IRRESTRICTO") String modoDeNavegacion,
            @RequestParam(name = "categoria", required = false, defaultValue = "") String categoria,
            @RequestParam(name = "provincia", required = false, defaultValue = "") String provincia,
            @RequestParam(name = "municipio", required = false, defaultValue = "") String municipio,
            @RequestParam(name = "ciudad", required = false, defaultValue = "") String ciudad,
            @RequestParam(name = "fechaMinima", required = false) String fechaMinima,
            @RequestParam(name = "fechaMaxima", required = false) String fechaMaxima,
            @RequestParam(name = "fechaCargaMinima", required = false) String fechaCargaMinima,
            @RequestParam(name = "fechaCargaMaxima", required = false) String fechaCargaMaxima,
            @RequestParam(name = "origen", required = false, defaultValue = "") String origen,
            @RequestParam(name = "page", required = false, defaultValue = "1") int page,
            Model model) {

        if (page < 1)
            page = 1;

        FiltrosHechosAux filtros = new FiltrosHechosAux();
        filtros.setCategoria(categoria.isEmpty() ? null : categoria);
        filtros.setProvincia(provincia.isEmpty() ? null : provincia);
        filtros.setMunicipio(municipio.isEmpty() ? null : municipio);
        filtros.setCiudad(ciudad.isEmpty() ? null : ciudad);
        filtros.setFechaMinima(fechaMinima != null && !fechaMinima.isEmpty() ? fechaMinima : null);
        filtros.setFechaMaxima(fechaMaxima != null && !fechaMaxima.isEmpty() ? fechaMaxima : null);
        filtros.setFechaCargaMinima(fechaCargaMinima != null && !fechaCargaMinima.isEmpty() ? fechaCargaMinima : null);
        filtros.setFechaCargaMaxima(fechaCargaMaxima != null && !fechaCargaMaxima.isEmpty() ? fechaCargaMaxima : null);
        filtros.setOrigen(origen.isEmpty() ? null : origen);
        filtros.setPage(page); // Restar 1 para el servicio (índice basado en 0)

        ColeccionNavegadaDTO coleccionNavegada = servicioAgregador.navegarColeccion(id,idFuenteProxy, filtros);

        model.addAttribute("coleccionId", id);
        model.addAttribute("idFuenteProxy", idFuenteProxy);

        // Agregar los datos al modelo
        model.addAttribute("hechos", coleccionNavegada.getPagina().getHechos());
        model.addAttribute("totalDePaginas", coleccionNavegada.getPagina().getTotalDePaginas());

        model.addAttribute("titulo", coleccionNavegada.getTitulo());
        model.addAttribute("categorias", servicioAgregador.pedirCategorias().getCategorias());
        model.addAttribute("provincias",servicioAgregador.pedirProvincias().getProvincias());
        model.addAttribute("municipios", servicioAgregador.pedirMunicipios().getMunicipios());
        model.addAttribute("ciudades", servicioAgregador.pedirCiudades().getCiudades());
        model.addAttribute("origenes", servicioAgregador.pedirOrigenes().getOrigenes());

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

        return "coleccion/navegar_coleccion";
    }

}
