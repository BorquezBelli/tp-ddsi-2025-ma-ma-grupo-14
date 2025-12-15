package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.controllers.auxiliares.FiltrosHechosAux;
import ar.utn.ba.vistas.dto.*;
import ar.utn.ba.vistas.exceptions.NotFoundException;
import ar.utn.ba.vistas.services.*;
import ar.utn.ba.vistas.services.storage.FileStorageService;
import ar.utn.ba.vistas.services.storage.StoredMedia;
import ar.utn.ba.vistas.utils.INormalizador;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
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

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Controller
@RequestMapping("/hechos")
public class HechoController {

    private final ServicioAgregador servicioAgregador;
    private final ServicioDinamica servicioDinamica;
    private final ServicioEstatico servicioEstatico;
    private final GeoRefService geoRefService;
    private final FileStorageService fileStorageService;
    private final AuthenticationService servicioUsuarios;
    private final ObjectMapper mapper;
    private final INormalizador normalizador;

    @Autowired
    public HechoController(ServicioAgregador servicioAgregador,
                   ServicioDinamica servicioDinamica,
                   ServicioEstatico servicioEstatico,
                   GeoRefService geoRefService,
                   FileStorageService fileStorageService,
                   AuthenticationService servicioUsuarios,
                   INormalizador normalizador) {
        this.servicioAgregador = servicioAgregador;
        this.servicioDinamica = servicioDinamica;
        this.servicioEstatico = servicioEstatico;
        this.geoRefService = geoRefService;
        this.fileStorageService = fileStorageService;
        this.servicioUsuarios = servicioUsuarios;
        this.mapper = new ObjectMapper();
        this.normalizador = normalizador;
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
            Model model) throws JsonProcessingException {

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

        for(HechoListadoDTO hecho : pagina.getHechos()){
            if(hecho.getFechaCarga() != null){
                LocalDateTime fechaCarga = normalizador.normalizarFecha(hecho.getFechaCarga());
                hecho.setFechaCarga(normalizador.enriquecerFecha(fechaCarga));
            }
            if(hecho.getFechaAcontecimiento() != null){
                LocalDateTime fechaAcontecimiento = normalizador.normalizarFecha(hecho.getFechaAcontecimiento());
                hecho.setFechaAcontecimiento(normalizador.enriquecerFecha(fechaAcontecimiento));
            }
        }

        model.addAttribute("coleccionId", null);     // no es una colección
        model.addAttribute("idFuenteProxy", null);   // no es una navegación por proxy

        // Resultados y paginación
        model.addAttribute("hechos", pagina.getHechos());
        model.addAttribute("totalDePaginas", pagina.getTotalDePaginas());

        // Catálogo (seguimos usando Agregador para estos)
        model.addAttribute("titulo", "Hechos");
        model.addAttribute("categorias", servicioAgregador.pedirCategorias().getCategorias());
        model.addAttribute("origenes", servicioAgregador.pedirOrigenes().getOrigenes());

        model.addAttribute("provinciasJson", mapper.writeValueAsString(geoRefService.obtenerProvincias()));
        model.addAttribute("municipiosJson", mapper.writeValueAsString(geoRefService.obtenerMunicipios()));
        model.addAttribute("ciudadesJson", mapper.writeValueAsString(geoRefService.obtenerCiudades()));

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

        return "hecho/mostrar_hechos";
    }


    @GetMapping("/{id}")
    public String mostrarHecho(@PathVariable String id,
                               @RequestParam(name = "idFuenteProxy", required = false) Integer idFuenteProxy,
                               Model model,
                               RedirectAttributes redirectAttributes){
        try {
            HechoDetalladoDTO hecho = servicioAgregador.pedirHechoPorId(id,idFuenteProxy);
            hecho.setAutorVisible(servicioUsuarios.findUsuarioById(hecho.getIdContribuyente()));

            if(hecho.getFechaReporte() != null){
                LocalDateTime fechaReporte = normalizador.normalizarFecha(hecho.getFechaReporte());
                hecho.setFechaReporte(normalizador.enriquecerFecha(fechaReporte));
            }
            if(hecho.getFechaAcontecimiento() != null){
                LocalDateTime fechaAcontecimiento = normalizador.normalizarFecha(hecho.getFechaAcontecimiento());
                hecho.setFechaAcontecimiento(normalizador.enriquecerFecha(fechaAcontecimiento));
            }

            model.addAttribute("hecho", hecho);
            model.addAttribute("titulo", hecho.getTitulo());

            if (!model.containsAttribute("solicitudEliminacionEnviada")) {
                model.addAttribute("solicitudEliminacionEnviada", false);
            }

            return "hecho/mostrar_hecho";
        }
        catch (NotFoundException ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/404";
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/importar-csvs")
    public String importarCsv(@RequestParam("file") MultipartFile file, RedirectAttributes redirectAttributes){
       redirectAttributes.addFlashAttribute("mensajeArchivoSubido", servicioEstatico.handleFileUpload(file));
       return "redirect:/hechos/importar-hechos";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/importar-hechos")
    public String mostrarImportarHechos(Model model, RedirectAttributes redirectAttributes){
        model.addAttribute("titulo", "Importar Hechos");
        return "hecho/importar_hechos";
    }

    @PreAuthorize("hasRole('CONTRIBUYENTE') or isAnonymous()")
    @GetMapping("/cargar")
    public String cargarHecho(
            Model model,
            HttpSession session
    ) {

        HechoDetalladoDTO dto = new HechoDetalladoDTO();

        model.addAttribute("hecho", dto);
        model.addAttribute("titulo", "Cargar Hecho");

        // Categorías desde Agregador (List<String>) con fallback silencioso
        List<String> categorias = java.util.List.of();
        try {
            CategoriasDTO resp = servicioAgregador.pedirCategorias();
            if (resp != null && resp.getCategorias() != null) {
                categorias = resp.getCategorias();
            }
        } catch (Exception ignored) {
        }
        model.addAttribute("categorias", categorias);

        // GeoRef
        model.addAttribute("provincias", geoRefService.obtenerProvincias());
        model.addAttribute("municipios", geoRefService.obtenerMunicipios());
        model.addAttribute("ciudades", geoRefService.obtenerCiudades());

        return "hecho/cargar_hecho";
    }


    @PostMapping("/crear")
    public String crearHecho(@ModelAttribute("hecho") HechoDetalladoDTO dto,
                             @RequestParam(name = "archivos", required = false) MultipartFile[] archivos,
                             Model model,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) throws JsonProcessingException {
        try {
            // Reforzar idContribuyente desde sesión (ignorar lo que venga del form si hay sesión)
            Object uid = session != null ? session.getAttribute("userId") : null;
            if (uid instanceof Long) {
                dto.setIdContribuyente((Long) uid);
            }

            List<StoredMedia> media = java.util.Collections.emptyList();
            if (archivos != null && archivos.length > 0) {
                media = fileStorageService.storeAll(archivos);
            }

            servicioDinamica.crearHecho(dto, media);

            redirectAttributes.addFlashAttribute(
                    "mensajeExito",
                    "El hecho fue cargado exitosamente."
            );

            return "redirect:/hechos/contribuyente";
        } catch (Exception e) {
            model.addAttribute("error", "Error al crear el hecho: " + e.getMessage());
            model.addAttribute("titulo", "Cargar Hecho");
            // Recargar combos mínimos para reintento
            //model.addAttribute("categorias", servicioAgregador.pedirCategorias().getCategorias());
            model.addAttribute("provinciasJson", mapper.writeValueAsString(geoRefService.obtenerProvincias()));
            model.addAttribute("municipiosJson", mapper.writeValueAsString(geoRefService.obtenerMunicipios()));
            model.addAttribute("ciudadesJson", mapper.writeValueAsString(geoRefService.obtenerCiudades()));
            redirectAttributes.addFlashAttribute(
                    "mensajeError",
                    "Error al crear el hecho: " + e.getMessage()
            );
            return "redirect:/hechos";

        }
    }

    @PreAuthorize("hasRole('CONTRIBUYENTE')")
    @GetMapping("/contribuyente")
    public String hechosDelContribuyente(Model model, HttpSession session) throws JsonProcessingException {
        Object uid = session != null ? session.getAttribute("userId") : null;
        Long contribuyenteId = (uid instanceof Long) ? (Long) uid : null;
        List<HechoDetalladoDTO> lista = servicioDinamica.obtenerHechosPorIdContribuyente(contribuyenteId);
        if (lista == null) lista = Collections.emptyList();

        for(HechoDetalladoDTO hecho : lista){
            if(hecho.getFechaReporte() != null){
                LocalDateTime fechaReporte = normalizador.normalizarFecha(hecho.getFechaReporte());
                hecho.setFechaReporte(normalizador.enriquecerFecha(fechaReporte));
            }
            if(hecho.getFechaAcontecimiento() != null){
                LocalDateTime fechaAcontecimiento = normalizador.normalizarFecha(hecho.getFechaAcontecimiento());
                hecho.setFechaAcontecimiento(normalizador.enriquecerFecha(fechaAcontecimiento));
            }
        }

        model.addAttribute("hechos", lista);
        model.addAttribute("titulo", "Mis hechos");
        return "hecho/hechos_contribuyente";
    }

    @PreAuthorize("hasRole('CONTRIBUYENTE')")
    @GetMapping("/modificar/{id}")
    public String modificarHecho(@PathVariable String id,
                                 Model model,
                                 RedirectAttributes redirectAttributes){
        try{
            HechoDetalladoDTO hecho = servicioDinamica.obtenerHechoPorId(id);
            model.addAttribute("hecho", hecho);
            prepararFormularioHecho(model);
            return "hecho/modificar_hecho";
        } catch (NotFoundException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            return "redirect:/404";
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    private void prepararFormularioHecho(Model model) throws JsonProcessingException{
        model.addAttribute("categorias", servicioAgregador.pedirCategorias().getCategorias());
        model.addAttribute("provinciasJson", mapper.writeValueAsString(geoRefService.obtenerProvincias()));
        model.addAttribute("municipiosJson", mapper.writeValueAsString(geoRefService.obtenerMunicipios()));
        model.addAttribute("ciudadesJson", mapper.writeValueAsString(geoRefService.obtenerCiudades()));
    }

    @PreAuthorize("hasRole('CONTRIBUYENTE')")
    @PostMapping("/modificado/{id}")
    public String hechoModificado(@PathVariable String id,
                                  @ModelAttribute("hecho") HechoDetalladoDTO hechoForm,
                                  RedirectAttributes redirectAttributes) {
        try {
            HechoModificadoDTO dto = mapToHechoModificadoDTO(id, hechoForm);
            servicioDinamica.enviarSolicitudEdicion(dto);
            redirectAttributes.addFlashAttribute("mensaje","Solicitud de modificación creada correctamente.");
            redirectAttributes.addFlashAttribute("solicitudEliminacionEnviada",false);
            return "redirect:/hechos/contribuyente/"+id;

        } catch (NotFoundException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
            return "redirect:/404";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error interno al procesar la solicitud.");
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
            return "redirect:/503";
        }
    }

    private HechoModificadoDTO mapToHechoModificadoDTO(String id, HechoDetalladoDTO hechoForm) {
        HechoModificadoDTO dto = new HechoModificadoDTO();
        dto.setId(id);
        dto.setTitulo(hechoForm.getTitulo());
        dto.setDescripcion(hechoForm.getDescripcion());
        dto.setCategoria(hechoForm.getCategoria());
        dto.setLatitud(hechoForm.getLatitud());
        dto.setLongitud(hechoForm.getLongitud());
        dto.setProvincia(hechoForm.getProvincia());
        dto.setMunicipio(hechoForm.getMunicipio());
        dto.setCiudad(hechoForm.getCiudad());
        dto.setIdContribuyente(hechoForm.getIdContribuyente());
        dto.setEliminado(false);
        dto.setFechaAcontecimiento(hechoForm.getFechaAcontecimiento());
        dto.setMultimedia(hechoForm.getContenidoMultimedia());
        return dto;
    }

    @PreAuthorize("hasRole('CONTRIBUYENTE')")
    @GetMapping("/contribuyente/{id}")
    public String mostrarHechoContribuyente(@PathVariable String id,
                                            Model model,
                                            HttpSession session,
                                            RedirectAttributes redirectAttributes) {
        try {
            DateTimeFormatter originalFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("d 'de' MMMM, yyyy. h:mm a", Locale.forLanguageTag("es"));

            HechoDetalladoDTO hecho = servicioDinamica.obtenerHechoPorId(id);
            hecho.setAutorVisible(servicioUsuarios.findUsuarioById(hecho.getIdContribuyente()));
            hecho.setOrigen("CONTRIBUYENTE");

            if(hecho.getFechaReporte() != null){
                LocalDateTime fechaReporte = normalizador.normalizarFecha(hecho.getFechaReporte());
                hecho.setFechaReporte(normalizador.enriquecerFecha(fechaReporte));
            }
            if(hecho.getFechaAcontecimiento() != null){
                LocalDateTime fechaAcontecimiento = normalizador.normalizarFecha(hecho.getFechaAcontecimiento());
                hecho.setFechaAcontecimiento(normalizador.enriquecerFecha(fechaAcontecimiento));
            }

            model.addAttribute("hecho", hecho);
            model.addAttribute("titulo", hecho.getTitulo());

            if (!model.containsAttribute("solicitudEliminacionEnviada")) {
                model.addAttribute("solicitudEliminacionEnviada", false);
            }

            return "hecho/mostrar_hecho";
        } catch (NotFoundException ex) {
            redirectAttributes.addFlashAttribute("mensaje", ex.getMessage());
            return "redirect:/404";
        }
    }

}
