package dds.ar.utn.agregador.controllers;


import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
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
    public List<HechoOutputDTO> findAll(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String provincia,
            @RequestParam(required = false) String municipio,
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            @RequestParam(required = false) String fechaReporteDesde,
            @RequestParam(required = false) String fechaReporteHasta,
            @RequestParam(required = false) String origen,
            @RequestParam(required = false) List<String> consensosNecesarios
    ) {

        CriteriosInputDTO criterios = hechoService.obtenerCriteriosInputDTO(categoria, ciudad, municipio, provincia,origen ,fechaAcontecimientoDesde, fechaAcontecimientoHasta, fechaReporteDesde, fechaReporteHasta);

        return hechoService.buscarTodosLosHechosActuales(criterios,consensosNecesarios);

    }

    @PostMapping("/informar")
    public List<HechoEstadisticasDTO> informarHechos(String fechaLimiteActualizacion){
        return hechoService.informarHechos(fechaLimiteActualizacion);
    }

    @GetMapping("/{id}")
    public HechoOutputDTO findById(@PathVariable String id, @RequestParam(required = false) Long idFuenteProxy) {
        return hechoService.buscarHechoDTOPorId(id,idFuenteProxy);
    }
}