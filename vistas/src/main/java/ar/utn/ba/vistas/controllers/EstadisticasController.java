package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.services.ServicioEstadistica;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping("/estadisticas")
public class EstadisticasController {
    private final ServicioEstadistica client;

    @GetMapping
    public String verDashboard(@RequestParam(required = false) String coleccionId,
                               @RequestParam(required = false) String categoria,
                               Model model) {

        String topProvinciaColeccion = client.topProvinciaColeccion(coleccionId).block();
        String topCategoria = client.topCategoria().block();
        String topProvinciaCategoria = client.topProvinciaDeCategoria(categoria).block();
        String topHoraCategoria = client.topHoraDeCategoria(categoria).block();
        String cantidadSpam = client.cantidadSolicitudesSpam().block();

        model.addAttribute("titulo", "Estadísticas");
        model.addAttribute("coleccionId", coleccionId);
        model.addAttribute("categoria", categoria);

        model.addAttribute("topProvinciaColeccion", vacioComoGuion(topProvinciaColeccion));
        model.addAttribute("topCategoria", vacioComoGuion(topCategoria));
        model.addAttribute("topProvinciaCategoria", vacioComoGuion(topProvinciaCategoria));
        model.addAttribute("topHoraCategoria", vacioComoGuion(topHoraCategoria));
        model.addAttribute("cantidadSpam", vacioComoGuion(cantidadSpam));

        return "estadisticas/estadisticas";
    }

    @GetMapping("/csv")
    public ResponseEntity<Resource> descargarCsv() {
        Resource csv = (Resource) client.descargarCSV().block();
        if (csv == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=estadisticas.csv")
                .body(csv);
    }

    private String vacioComoGuion(String s) {
        return (s == null || s.isBlank()) ? "—" : s;
    }
}
