package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hechos")
public class HechoController {

    @Autowired
    private IHechoService hechoService;

    //se puede tener un seeder de hechos

    @GetMapping
    public List<HechoOutputDTO> findAll() {
        return hechoService.findAll();
    }

    @PutMapping("/id/etiquetas")
    public void etiquetar(@RequestParam String id, @RequestBody EtiquetaInputDTO etiquetaOutputDTO) {
        hechoService.etiquetar(id, etiquetaOutputDTO);
    }
}