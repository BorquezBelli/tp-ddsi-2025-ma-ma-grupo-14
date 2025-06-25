package dds.ar.utn.dinamica.controllers;


import dds.ar.utn.dinamica.models.dtos.externals.output.HechoOutputExternalDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/hechos")
public class HechoController {

    @Autowired
    private IHechoService hechoService;

    @GetMapping("/agregador")
    public List<HechoOutputExternalDTO> findAllAgregador() {
        return hechoService.findAllAgregador();
    }

    //@GetMapping("/agregagador/modificados")
    //TODO: mandar solo los hechos modificados

    @GetMapping("/agregador/{id}")
    public HechoOutputExternalDTO findByIdAgregador(@PathVariable Long id) {
        return hechoService.findByIdAgregador(id);
    }

    @GetMapping("/admin")
    public List<HechoOutputDTO> findAllAdmin() {
        return hechoService.findAllAdmin();
    }

    @GetMapping("/admin/{id}")
    public HechoOutputDTO findByIdAdmin(@PathVariable Long id) {
        return hechoService.findByIdAdmin(id);
    }

}