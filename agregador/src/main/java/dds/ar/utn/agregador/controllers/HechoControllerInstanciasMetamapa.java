package dds.ar.utn.agregador.controllers;


import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.services.hechos.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/metamapa/hechos")
public class HechoControllerInstanciasMetamapa {

    @Autowired
    private IHechoService hechoService;

    @GetMapping
    public Set<HechoOutputDTO> findAll() {
        return hechoService.buscarTodosLosHechosActuales();
    } //todo agregar query params

    @PostMapping("/informar")
    public List<HechoEstadisticasDTO> informarHechos(String fechaLimiteActualizacion){
        return hechoService.informarHechos(fechaLimiteActualizacion);
    }

    @GetMapping("/{id}")
    public HechoOutputDTO findById(@PathVariable String id, @RequestParam(required = false) Long idFuenteProxy) {
        return hechoService.buscarHechoDTOPorId(id,idFuenteProxy);
    }
}