package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.controllers.auxiliares.FiltrosHechosAux;
import ar.utn.ba.vistas.dto.HechoDetalladoDTO;
import ar.utn.ba.vistas.dto.PaginaDeHechos;
import ar.utn.ba.vistas.exceptions.NotFoundException;
import ar.utn.ba.vistas.services.GeoRefService;
import ar.utn.ba.vistas.services.ServicioAgregador;
import ar.utn.ba.vistas.services.ServicioDinamica;
import ar.utn.ba.vistas.services.ServicioEstatico;
import ar.utn.ba.vistas.services.storage.FileStorageService;
import ar.utn.ba.vistas.services.storage.StoredMedia;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/hechos")
//@RequiredArgsConstructor
public class HechoController {

    private final ServicioAgregador servicioAgregador;
    private final ServicioDinamica servicioDinamica;
    private final ServicioEstatico servicioEstatico;
    private final GeoRefService geoRefService;
    private final FileStorageService fileStorageService;

    @Autowired
    public HechoController(ServicioAgregador servicioAgregador,
                   ServicioDinamica servicioDinamica,
                   ServicioEstatico servicioEstatico,
                   GeoRefService geoRefService,
                   FileStorageService fileStorageService) {
        this.servicioAgregador = servicioAgregador;
        this.servicioDinamica = servicioDinamica;
        this.servicioEstatico = servicioEstatico;
        this.geoRefService = geoRefService;
        this.fileStorageService = fileStorageService;
    }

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
        model.addAttribute("provincias", provincias);
        model.addAttribute("municipios", municipios);
        model.addAttribute("ciudades", ciudades);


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
        model.addAttribute("modoDeNavegacion", null);



        //CREO USUARIO FAKE PARA TESTEO
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        "usuarioDev",
                        "passwordDummy",
                        List.of(new SimpleGrantedAuthority("ADMIN"))
                );
        SecurityContextHolder.getContext().setAuthentication(auth);

        return "hecho/mostrar_hechos";
    }


    @GetMapping("/{id}")
    public String mostrarHecho(@PathVariable String id,
                               @RequestParam(name = "idFuenteProxy", required = false) Integer idFuenteProxy,
                               Model model,
                               RedirectAttributes redirectAttributes){
        try {
            HechoDetalladoDTO hecho = servicioAgregador.pedirHechoPorId(id,idFuenteProxy);
            model.addAttribute("hecho", hecho);
            model.addAttribute("titulo", hecho.getTitulo());


            //CREO USUARIO FAKE PARA TESTEO
            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(
                            "usuarioDev",
                            "passwordDummy",
                            List.of(new SimpleGrantedAuthority("ADMIN"))
                    );
            SecurityContextHolder.getContext().setAuthentication(auth);

            return "hecho/mostrar_hecho";
        }
        catch (NotFoundException ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/404";
        }
    }

    @PostMapping("/importar-csvs")
    public String importarCsv(@RequestParam("file") MultipartFile file){
        return servicioEstatico.handleFileUpload(file);
    }

    @GetMapping("/importar-hechos")
    public String mostrarImportarHechos(Model model, RedirectAttributes redirectAttributes){
        return "hecho/importar_hechos";
    }

    @PreAuthorize("hasRole('CONTRIBUYENTE') or isAnonymous()")
    @GetMapping("/cargar")
    public String cargarHecho(Model model, HttpSession session, Authentication authentication){
        HechoDetalladoDTO dto = new HechoDetalladoDTO();
        Object uid = session != null ? session.getAttribute("userId") : null;
        if (uid instanceof Long) {
            dto.setIdContribuyente((Long) uid);
        }
        model.addAttribute("hecho", dto);
        model.addAttribute("titulo", "Cargar Hecho");
        //model.addAttribute("categorias", servicioAgregador.pedirCategorias().getCategorias());
        return "hecho/cargar_hecho";
    }

    @PostMapping("/crear")
    public String crearHecho(@ModelAttribute("hecho") HechoDetalladoDTO dto,
                             @RequestParam String provincia,
                             @RequestParam String municipio,
                             @RequestParam(name = "ciudad") String localidad,
                             @RequestParam(name = "direccionExacta", required = false) String direccionExacta,
                             @RequestParam(name = "archivos", required = false) MultipartFile[] archivos,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes,
                             HttpSession session){
        /*
        try {
            // Reforzar idContribuyente desde sesión (ignorar lo que venga del form si hay sesión)
            Object uid = session != null ? session.getAttribute("userId") : null;
            if (uid instanceof Long) {
                dto.setIdContribuyente((Long) uid);
            }
            // Geocodificación server-side
            geoRefService.punto(provincia, municipio, localidad)
                    .ifPresent(p -> {
                        dto.setLatitud(p.lat());
                        dto.setLongitud(p.lon());
                    });

            List<StoredMedia> media = java.util.Collections.emptyList();
            if (archivos != null && archivos.length > 0) {
                media = fileStorageService.storeAll(archivos);
            }

            HechoDetalladoDTO hechoCreado = servicioDinamica.crearHecho(dto, media);
            return "redirect:/hechos/";
        } catch (Exception e) {
            model.addAttribute("error", "Error al crear el hecho: " + e.getMessage());
            model.addAttribute("titulo", "Cargar Hecho");
            // Recargar combos mínimos para reintento
            model.addAttribute("categorias", servicioAgregador.pedirCategorias().getCategorias());
            model.addAttribute("provincias", geoRefService.nombresProvincias());
            model.addAttribute("municipios", List.of());
            model.addAttribute("ciudades", List.of());
            return "hecho/cargar_hecho";
        }*/
        return null;
    }

    @GetMapping("/contribuyente")
    public String hechosDelContribuyente(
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
            Model model){

        if (page<1) page = 1;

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


        /* TODO
        - obtener hechos del contribuyente logueado
        - Reciclar listarHechos, es casi un copypaste :p
         */
        return "hecho/hechos_contribuyente";
    }

    //@GetMapping("/geocodificar")
    @ResponseBody
    public Map<String, Object> geocodificar(@RequestParam String provincia,
                                            @RequestParam String municipio,
                                            @RequestParam(name = "ciudad") String localidad,
                                            @RequestParam(name = "direccion", required = false) String direccion){
        /*var puntoOpt = geoRefService.punto(provincia, municipio, localidad);
        Map<String, Object> resp = new HashMap<>();
        if(puntoOpt.isPresent()){
            var p = puntoOpt.get();
            resp.put("latitud", p.lat());
            resp.put("longitud", p.lon());
        } else {
            resp.put("latitud", null);
            resp.put("longitud", null);
        }
        return resp;*/
        return null;
    }


}
