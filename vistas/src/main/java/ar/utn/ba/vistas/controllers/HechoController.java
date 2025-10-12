package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.controllers.auxiliares.FiltrosHechosAux;
import ar.utn.ba.vistas.dto.HechoDetalladoDTO;
import ar.utn.ba.vistas.dto.PaginaDeHechos;
import ar.utn.ba.vistas.services.ServicioAgregador;
import ar.utn.ba.vistas.services.ServicioDinamica;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/hechos")
@RequiredArgsConstructor
public class HechoController {

    @Autowired
    private final ServicioAgregador servicioAgregador;

    @Autowired
    private final ServicioDinamica servicioDinamica;

    @GetMapping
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
            @RequestParam(name = "page", required = false, defaultValue = "1") int page,
            Model model) {

        if (page < 1) page = 1;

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

        PaginaDeHechos pagina = servicioAgregador.pedirHechos(filtros);

        model.addAttribute("coleccionId", null); // Indicamos que no es una colección
        model.addAttribute("idFuenteProxy", null); // Indicamos que no es una colección
        // Agregar los datos al modelo
        model.addAttribute("hechos", pagina.getHechos());
        model.addAttribute("totalDePaginas", pagina.getTotalDePaginas());

        model.addAttribute("titulo", "Hechos");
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

        return "hecho/mostrar_hechos";
    }

    @GetMapping("/{id}")
    public String mostrarHecho(@PathVariable String id,
                               @RequestParam(name = "idFuenteProxy", required = false) int idFuenteProxy, //todo tener en cuenta en la maqueta
                               Model model) {
        HechoDetalladoDTO hecho = servicioAgregador.pedirHechoPorId(id,idFuenteProxy);
        if(hecho == null){
            model.addAttribute("titulo", "Hecho no encontrado");
            return "base"; //TODO hacer una pagina de 404
        }
        model.addAttribute("hecho", hecho);
        model.addAttribute("titulo", hecho.getTitulo());
        return "hecho/mostrar_hecho";

    }

    @GetMapping("/cargar")
        public String cargarHecho(Model model){
            model.addAttribute("hecho", new HechoDetalladoDTO());
            model.addAttribute("titulo", "Cargar Hecho");
//            model.addAttribute("categorias", servicioAgregador.pedirCategorias().getCategorias()); TODO
//            model.addAttribute("provincias", servicioAgregador.pedirProvincias().getProvincias());
            return "hecho/cargar_hecho";
    }

    @PostMapping("/crear")
    public String crearHecho(@ModelAttribute("hecho")HechoDetalladoDTO dto,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes){
        try {
            HechoDetalladoDTO hechoCreado = servicioDinamica.crearHecho(dto);
            return "redirect:/hechos/" + dto.getId();
        }/*catch(ProvinciaInvalida e){
            bindingResult.rejectValue("provincia", "error.provincia", "Provincia inválida");
            model.addAttribute("titulo", "Cargar Hecho");
            return "hecho/cargar_hecho";
        }*/
        catch (Exception e) {
            model.addAttribute("error", "Error al crear el hecho: " + e.getMessage());
            model.addAttribute("titulo", "Cargar Hecho");
            return "hecho/cargar_hecho"; //TODO manejar el error
        }
    }
}
