package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/hechos")
public class HechoController {

    @Autowired
    private IHechoService hechoService;

    //se puede tener un seeder de hechos

    @GetMapping
    public Mono<List<HechoOutputDTO>> findAll() {
        return hechoService.findAllHechosDTO();
    }

    @PutMapping("/{id}/etiquetas")
    public void etiquetar(@PathVariable String id, @RequestBody EtiquetaInputDTO etiquetaOutputDTO) {
        hechoService.etiquetar(id, etiquetaOutputDTO);
    }

    @GetMapping("/{id}")
    public HechoOutputDTO findById(@PathVariable String id) {
        return hechoService.findById(id);
    }

    @PutMapping
    public HechoOutputDTO crear(@RequestBody HechoInputDTO hechoInputDTO) {
        return hechoService.crearManualmente(hechoInputDTO);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        hechoService.eliminar(id);
    }
}