package dds.ar.utn.agregador.controllers;


import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.services.hechos.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.Set;

@RestController
@RequestMapping("/api/metamapa/hechos")
public class HechoControllerInstanciasMetamapa {

    @Autowired
    private IHechoService hechoService;

    @GetMapping
    public Set<HechoOutputDTO> findAll() {
        return hechoService.buscarTodosLosHechosDTOActuales();
    }

    @PutMapping
    public HechoOutputDTO crear(@RequestBody HechoInputDTO hechoInputDTO) {
        return hechoService.crearHechoManualmente(hechoInputDTO);
    }

}