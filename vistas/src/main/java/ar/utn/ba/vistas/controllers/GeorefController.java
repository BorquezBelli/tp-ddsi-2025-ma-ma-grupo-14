package ar.utn.ba.vistas.controllers;

import ar.utn.ba.vistas.services.GeoRefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/georef")
public class GeorefController {

    @Autowired
    private final GeoRefService geoRefService;

    public GeorefController(GeoRefService geoRefService) {
        this.geoRefService = geoRefService;
    }

    @GetMapping("/provincias")
    public List<String> provincias() {
        return geoRefService.nombresProvincias();
    }

    @GetMapping("/municipios")
    public List<String> municipios(@RequestParam String provincia) {
        return geoRefService.nombresMunicipios(provincia);
    }

    @GetMapping("/ciudades")
    public List<String> ciudades(@RequestParam String provincia, @RequestParam String municipio) {
        return geoRefService.nombresLocalidades(provincia, municipio); // o listarCiudades(...)
    }
}
