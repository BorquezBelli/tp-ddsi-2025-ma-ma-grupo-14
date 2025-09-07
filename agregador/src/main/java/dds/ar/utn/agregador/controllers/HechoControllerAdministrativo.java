package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.services.hechos.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/administrativa/hechos")
public class HechoControllerAdministrativo {

    @Autowired
    private IHechoService hechoService;

    @GetMapping
    public Set<HechoOutputDTO> findAll() {
        return hechoService.buscarTodosLosHechosDTOActuales();
    }

    @PutMapping("/{id}/etiquetas")
    public void etiquetar(@PathVariable String id, @RequestBody EtiquetaInputDTO etiquetaOutputDTO) {
        hechoService.etiquetar(id, etiquetaOutputDTO);
    }

    @GetMapping("/{id}")
    public HechoOutputDTO findById(@PathVariable String id, @RequestParam(required = false) Long idFuenteProxy) {
        return hechoService.buscarHechoDTOPorId(id,idFuenteProxy);
    }

}