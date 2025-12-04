package dds.ar.utn.controllers;

import dds.ar.utn.models.dto.output.CiudadDTO;
import dds.ar.utn.models.dto.output.MunicipioDTO;
import dds.ar.utn.models.dto.output.ProvinciaDTO;
import dds.ar.utn.services.IGeoRefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/geoRef")
public class GeoRefController {

    @Autowired
    private IGeoRefService geoRefService;

    @GetMapping("/provincias")
    public List<ProvinciaDTO> findAllProvincias() {
        return geoRefService.findAllProvincias();
    }

    @GetMapping("/municipios")
    public List<MunicipioDTO> findAllMunicipios() {
        return geoRefService.findAllMunicipios();
    }

    @GetMapping("/ciudades")
    public List<CiudadDTO> findAllCiudades(){
        return geoRefService.findAllCiudades();
    }


}
