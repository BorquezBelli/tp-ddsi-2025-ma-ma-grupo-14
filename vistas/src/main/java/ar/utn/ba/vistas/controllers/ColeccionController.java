package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.controllers.auxiliares.FiltrosHechosAux;
import ar.utn.ba.vistas.dto.ColeccionNavegadaDTO;
import ar.utn.ba.vistas.dto.PaginaDeColeccionesDTO;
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
        PaginaDeColeccionesDTO paginaDeColecciones = servicioAgregador.mostrarColeccionesPaginadas(pagina);

        model.addAttribute("colecciones", paginaDeColecciones.getColecciones());
        model.addAttribute("titulo", "Colecciones");
        model.addAttribute("currentPage", paginaDeColecciones.getPagina());
        model.addAttribute("totalPages", paginaDeColecciones.getTotalPaginas());

        return "coleccion/mostrar_colecciones";
    }

    @GetMapping("/navegar/{id}")
    public String navegarColeccion(
            @PathVariable String id,
            @RequestParam(required = false) Long idFuenteProxy, //todo tener en cuenta en la maqueta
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

    @GetMapping("/crear")
    public String mostrarFormularioCreacion(Model model) {
        FormularioColeccionDTO formularioColeccion = new FormularioColeccionDTO();
        this.prepararFormulario(model, formularioColeccion);
        return "coleccion/formularioColeccion";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model) {
        //todo parte del servicioAgregador
        FormularioColeccionDTO formularioColeccion = servicioAgregador.obtenerColeccion(id);
        if (coleccion == null) {
            throw new ColeccionNoEncontradaException();
        }
        prepararFormulario(model, coleccion);
        return "coleccion/formularioColeccion";
    }

    @PostMapping("/editar")
    public String procesarFormulario(@ModelAttribute FormularioColeccionDTO coleccionDTO) {
        if (coleccionDTO.getIdDeColeccion() == null) {
            //todo parte del servicioAgregador
            servicioAgregador.crearColeccion(coleccionDTO);
        } else {
            //todo parte del servicioAgregador
            servicioAgregador.actualizarColeccion(coleccionDTO);
        }
        return "redirect:/colecciones";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarColeccion(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            //todo: eliminar coleccion del lado del servicioAgregador
            servicioAgregador.eliminarColeccion(id);
            //esto de redirectAttibutes es re piola para mensajes de confirmacion de operacion gracias gpt
            redirectAttributes.addFlashAttribute("mensajeDeExtio", "Se eliminó la colección correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeDeError", "Hubo un error, no se pudo eliminar la colección.");
        }
        return "redirect:/colecciones";
    }

    private void prepararFormulario(Model model, ColeccionDTO coleccion) {
        model.addAttribute("coleccion", coleccion);
        model.addAttribute("categorias", servicioAgregador.pedirCategorias());
        model.addAttribute("provincias", servicioAgregador.pedirProvincias());
        model.addAttribute("municipios", servicioAgregador.pedirMunicipios());
        //todo pedir ciudades???
        model.addAttribute("ciudades", servicioAgregador.pedirCiudades());
        model.addAttribute("origenes", servicioAgregador.pedirOrigenes());
        //todo pedir fuentes
        model.addAttribute("fuentes", servicioAgregador.obtenerFuentes());
        model.addAttribute("consensosPosibles", List.of("MULTIPLESMENCIONES", "MAYORIASIMPLE", "ABSOLUTA"));
    }

}
