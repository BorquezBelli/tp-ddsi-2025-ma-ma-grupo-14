package dds.ar.utn.dinamica.controllers;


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

    @GetMapping
    public Mono<List<HechoOutputDTO>> findAll() {
        return hechoService.findAll();
    }

    @GetMapping("/{id}")y e
    public Mono<HechoOutputDTO> findById(@PathVariable Long id) {
        return hechoService.findById(id);
    }

}