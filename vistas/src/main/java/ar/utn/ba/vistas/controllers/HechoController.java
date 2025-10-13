package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.controllers.auxiliares.FiltrosHechosAux;
import ar.utn.ba.vistas.dto.HechoDetalladoDTO;
import ar.utn.ba.vistas.dto.PaginaDeHechos;
import ar.utn.ba.vistas.exceptions.NotFoundException;
import ar.utn.ba.vistas.services.GeoRefService;
import ar.utn.ba.vistas.services.ServicioAgregador;
import ar.utn.ba.vistas.services.ServicioDinamica;
import ar.utn.ba.vistas.services.GeoRefService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/hechos")
@RequiredArgsConstructor
public class HechoController {

    @Autowired
    private final ServicioAgregador servicioAgregador;

    @Autowired
    private final ServicioDinamica servicioDinamica;

    @Autowired
    private final GeoRefService geoRefService;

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

        // ---------- Filtros para el Agregador ----------
        FiltrosHechosAux filtros = new FiltrosHechosAux();
        filtros.setCategoria(categoria.isEmpty() ? null : categoria);
        filtros.setProvincia(provincia.isEmpty() ? null : provincia);
        filtros.setMunicipio(municipio.isEmpty() ? null : municipio);
        filtros.setCiudad(ciudad.isEmpty() ? null : ciudad);
        filtros.setFechaMinima((fechaMinima != null && !fechaMinima.isEmpty()) ? fechaMinima : null);
        filtros.setFechaMaxima((fechaMaxima != null && !fechaMaxima.isEmpty()) ? fechaMaxima : null);
        filtros.setFechaCargaMinima((fechaCargaMinima != null && !fechaCargaMinima.isEmpty()) ? fechaCargaMinima : null);
        filtros.setFechaCargaMaxima((fechaCargaMaxima != null && !fechaCargaMaxima.isEmpty()) ? fechaCargaMaxima : null);
        filtros.setOrigen(origen.isEmpty() ? null : origen);
        filtros.setPage(page - 1); // backend 0-based

        PaginaDeHechos pagina = servicioAgregador.pedirHechos(filtros);

        // ---------- Combos desde GEOREF (cascada obligatoria) ----------
        // Provincias: siempre
        List<String> provincias = geoRefService.nombresProvincias();

        // Municipios: solo si hay provincia seleccionada
        List<String> municipios = (provincia != null && !provincia.isEmpty())
                ? geoRefService.nombresMunicipios(provincia)
                : List.of();

        // Ciudades/Localidades: solo si hay provincia + municipio
        List<String> ciudades = (provincia != null && !provincia.isEmpty()
                && municipio != null && !municipio.isEmpty())
                ? geoRefService.nombresLocalidades(provincia, municipio) // o listarCiudades(...)
                : List.of();

        model.addAttribute("coleccionId", null);     // no es una colección
        model.addAttribute("idFuenteProxy", null);   // no es una navegación por proxy

        // Resultados y paginación
        model.addAttribute("hechos", pagina.getHechos());
        model.addAttribute("totalDePaginas", pagina.getTotalDePaginas());

        // Catálogo (seguimos usando Agregador para estos)
        model.addAttribute("titulo", "Hechos");
        model.addAttribute("categorias", servicioAgregador.pedirCategorias().getCategorias());
        model.addAttribute("origenes", servicioAgregador.pedirOrigenes().getOrigenes());

        // GEOREF en cascada (reemplaza los pedir* del Agregador)
        model.addAttribute("provincias", geoRefService.nombresProvincias());
        model.addAttribute("municipios", geoRefService.nombresMunicipios(provincia));
        model.addAttribute("ciudades",   geoRefService.nombresLocalidades(provincia, municipio));


        // Mantener selección en la vista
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
                               @RequestParam(name = "idFuenteProxy", required = false) Integer idFuenteProxy, //todo tener en cuenta en la maqueta
                               Model model,
                               RedirectAttributes redirectAttributes){
        try {
            HechoDetalladoDTO hecho = servicioAgregador.pedirHechoPorId(id,idFuenteProxy);
            model.addAttribute("hecho", hecho);
            model.addAttribute("titulo", hecho.getTitulo());
            return "hecho/mostrar_hecho";
        }
        catch (NotFoundException ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/404";
        }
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
            return "redirect:/hechos/"/* + (hechoCreado != null ? hechoCreado.getId() : dto.getId())*/;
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

    @GetMapping("/geocodificar")
    @ResponseBody
    public Map<String, Object> geocodificar(@RequestParam String provincia,
                                            @RequestParam String municipio,
                                            @RequestParam(name = "ciudad") String localidad,
                                            @RequestParam(name = "direccion", required = false) String direccion){
        var puntoOpt = geoRefService.punto(provincia, municipio, localidad);
        Map<String, Object> resp = new HashMap<>();
        if(puntoOpt.isPresent()){
            var p = puntoOpt.get();
            resp.put("latitud", p.lat());
            resp.put("longitud", p.lon());
        } else {
            resp.put("latitud", null);
            resp.put("longitud", null);
        }
        return resp;
    }

    // ===== Endpoints GeoRef para selects dependientes (solo UI) =====
    @GetMapping("/georef/provincias")
    @ResponseBody
    public List<Map<String, String>> provinciasGeoref(){
        return geoRefService.provincias().stream()
                .map(p -> {
                    Map<String, String> m = new HashMap<>();
                    m.put("id", p.id());
                    m.put("nombre", p.nombre());
                    return m;
                })
                .collect(Collectors.toList());
    }

    @GetMapping("/georef/municipios")
    @ResponseBody
    public List<Map<String, String>> municipiosGeoref(@RequestParam String provincia){
        return geoRefService.municipiosDeProvincia(provincia).stream()
                .map(mu -> {
                    Map<String, String> m = new HashMap<>();
                    m.put("id", mu.id());
                    m.put("nombre", mu.nombre());
                    return m;
                })
                .collect(Collectors.toList());
    }

    @GetMapping("/georef/localidades")
    @ResponseBody
    public List<Map<String, String>> localidadesGeoref(@RequestParam String provincia,
                                                       @RequestParam String municipio){
        return geoRefService.localidadesDeMunicipio(provincia, municipio).stream()
                .map(lo -> {
                    Map<String, String> m = new HashMap<>();
                    m.put("id", lo.id());
                    m.put("nombre", lo.nombre());
                    return m;
                })
                .collect(Collectors.toList());
    }


}
