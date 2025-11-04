package dds.ar.utn.controllers;

import dds.ar.utn.models.dto.ProvinciaDTO;
import dds.ar.utn.services.IGeoRefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/georef")
public class GeoRefController {

    @Autowired
    private IGeoRefService geoRefService;

    @GetMapping
    public List<ProvinciaDTO> findAllProvincias(){
        return geoRefService.findAllProvincias();
    }
}
