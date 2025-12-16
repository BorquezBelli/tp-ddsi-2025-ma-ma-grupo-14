package dds.ar.utn.agregador.controllers;


import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoListadoDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.services.hechos.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/metamapa/hechos")
public class HechoControllerInstanciasMetamapa {

    @Autowired
    private IHechoService hechoService;
    //NO PROTEGER
    @GetMapping
    public List<HechoListadoDTO> findAll(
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

        List<HechoListadoDTO> hechos=  hechoService.buscarTodosLosHechosActuales(criterios,consensosNecesarios);

        if(hechos!=null && !hechos.isEmpty()){
            return hechos;
        }
        return new ArrayList<>();

    }
    //NO PROTEGER
    @PostMapping("/informar")
    public List<HechoEstadisticasDTO> informarHechos(String fechaLimiteActualizacion){

        List<HechoEstadisticasDTO> hechos = hechoService.informarHechos(fechaLimiteActualizacion);

        if(hechos!=null && !hechos.isEmpty()){
            return hechos;
        }
        return new ArrayList<>();
    }
    //NO PROTEGER
    @GetMapping("/{id}")
    public HechoOutputDTO findById(@PathVariable String id, @RequestParam(required = false) Long idFuenteProxy) {
        return hechoService.buscarHechoDTOPorId(id,idFuenteProxy);
    }
}