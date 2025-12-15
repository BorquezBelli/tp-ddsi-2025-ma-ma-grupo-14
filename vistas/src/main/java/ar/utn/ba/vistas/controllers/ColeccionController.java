package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.controllers.auxiliares.FiltrosHechosAux;
import ar.utn.ba.vistas.dto.*;
import ar.utn.ba.vistas.exceptions.NotFoundException;
import ar.utn.ba.vistas.services.GeoRefService;
import ar.utn.ba.vistas.utils.INormalizador;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ar.utn.ba.vistas.services.ServicioAgregador;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;



@Controller
@RequestMapping("/colecciones")
//@RequiredArgsConstructor
public class ColeccionController {

    private final ServicioAgregador servicioAgregador;
    private final GeoRefService geoRefService;
    private final ObjectMapper mapper;
    private final INormalizador normalizador;

    @Autowired
    public ColeccionController(ServicioAgregador servicioAgregador, GeoRefService geoRefService, INormalizador normalizador){
        this.servicioAgregador = servicioAgregador;
        this.geoRefService = geoRefService;
        this.mapper = new ObjectMapper();
        this.normalizador = normalizador;
    }

    @GetMapping
    public String listarColecciones(@RequestParam(defaultValue = "1") int pagina, Model model, Authentication authentication) {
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
            @RequestParam(required = false) Long idFuenteProxy,
            @RequestParam(required = false, defaultValue = "IRRESTRICTA") String modoDeNavegacion,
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
            Model model) throws JsonProcessingException {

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
        filtros.setPage(page-1);

        PaginaDeHechos coleccionNavegada = servicioAgregador.navegarColeccion(id,idFuenteProxy, modoDeNavegacion, filtros);

        for(HechoListadoDTO hecho : coleccionNavegada.getHechos()){
            if(hecho.getFechaCarga() != null){
                LocalDateTime fechaCarga = normalizador.normalizarFecha(hecho.getFechaCarga());
                hecho.setFechaCarga(normalizador.enriquecerFecha(fechaCarga));
            }
            if(hecho.getFechaAcontecimiento() != null){
                LocalDateTime fechaAcontecimiento = normalizador.normalizarFecha(hecho.getFechaAcontecimiento());
                hecho.setFechaAcontecimiento(normalizador.enriquecerFecha(fechaAcontecimiento));
            }
        }

        model.addAttribute("coleccionId", id);
        model.addAttribute("idFuenteProxy", idFuenteProxy);
        model.addAttribute("modoDeNavegacion", modoDeNavegacion);

        // Agregar los datos al modelo
        model.addAttribute("hechos", coleccionNavegada.getHechos());
        model.addAttribute("totalDePaginas", coleccionNavegada.getTotalDePaginas());

        model.addAttribute("categorias", servicioAgregador.pedirCategorias().getCategorias());
        model.addAttribute("origenes", servicioAgregador.pedirOrigenes().getOrigenes());

        model.addAttribute("provinciasJson", mapper.writeValueAsString(geoRefService.obtenerProvincias()));
        model.addAttribute("municipiosJson", mapper.writeValueAsString(geoRefService.obtenerMunicipios()));
        model.addAttribute("ciudadesJson", mapper.writeValueAsString(geoRefService.obtenerCiudades()));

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

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/crear")
    public String mostrarFormularioCreacion(Model model) throws JsonProcessingException {
        FormularioColeccionDTO formularioColeccion = new FormularioColeccionDTO();//formulario vacio, con nada seleccionado
        prepararFormulario(model, formularioColeccion);//el mismo de antes
        model.addAttribute("titulo", "Crear una colección");
        return "coleccion/formularioColeccion";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable String id, Model model,RedirectAttributes redirectAttributes) {
        try{
            FormularioColeccionDTO formularioColeccion = servicioAgregador.obtenerColeccion(id);
            prepararFormulario(model, formularioColeccion);
            return "coleccion/formularioColeccion";
        } catch (NotFoundException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            return "redirect:/404";
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/editar")
    public String procesarFormulario(@ModelAttribute FormularioColeccionDTO formularioColeccionDTO, RedirectAttributes redirectAttributes) {
        if (formularioColeccionDTO.getId() == null || formularioColeccionDTO.getId().isBlank()) {
            try {
                servicioAgregador.crearColeccion(formularioColeccionDTO);
                return "redirect:/colecciones";
            } catch (Exception ex) {
                redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
                redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
                return "redirect:/503";
            }
        } else {
            try {
                servicioAgregador.actualizarColeccion(formularioColeccionDTO);
                redirectAttributes.addFlashAttribute("mensaje", "Colección actualizada exitosamente.");
                redirectAttributes.addFlashAttribute("tipoMensaje", "success");
                return "redirect:/colecciones";
            } catch (NotFoundException e) {
                redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
                redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
                return "redirect:/404";
            } catch (Exception ex) {
                redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
                redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
                return "redirect:/503";
            }
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/eliminar/{id}")
    public String eliminarColeccion(@PathVariable("id") String id, RedirectAttributes redirectAttributes) {
        try {
            servicioAgregador.eliminarColeccion(id);
            redirectAttributes.addFlashAttribute("mensaje", "Colección eliminada exitosamente.");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
            return "redirect:/colecciones";
        } catch (NotFoundException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
            return "redirect:/404";
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
            return "redirect:/503";
        }
    }

    private void prepararFormulario(Model model, FormularioColeccionDTO coleccion) throws JsonProcessingException {
        model.addAttribute("coleccion", coleccion);
        model.addAttribute("categorias", servicioAgregador.pedirCategorias().getCategorias());
        model.addAttribute("origenes", servicioAgregador.pedirOrigenes().getOrigenes());
        model.addAttribute("fuentes", servicioAgregador.pedirFuentes().getFuentes());
        model.addAttribute("consensosPosibles", List.of("MULTIPLESMENCIONES", "MAYORIASIMPLE", "ABSOLUTA"));
        model.addAttribute("provinciasJson", mapper.writeValueAsString(geoRefService.obtenerProvincias()));
        model.addAttribute("municipiosJson", mapper.writeValueAsString(geoRefService.obtenerMunicipios()));
        model.addAttribute("ciudadesJson", mapper.writeValueAsString(geoRefService.obtenerCiudades()));
    }
}
