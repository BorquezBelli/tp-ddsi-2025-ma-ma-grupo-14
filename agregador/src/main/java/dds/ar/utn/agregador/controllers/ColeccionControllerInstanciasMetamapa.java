package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.externals.outputs.ColeccionEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoListadoDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarColeccionOutputDTO;
import dds.ar.utn.agregador.models.exceptions.CoordenadaIncompletaException;
import dds.ar.utn.agregador.services.colecciones.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/metamapa/colecciones")
public class ColeccionControllerInstanciasMetamapa {

    @Autowired
    private IColeccionService coleccionService;

    //NO PROTEGER
    @GetMapping("/{id}/hechos")
    public List<HechoListadoDTO> navegarColeccion(
            @PathVariable String id,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) String municipio,
            @RequestParam(required = false) String provincia,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            @RequestParam(required = false) String fechaReporteDesde,
            @RequestParam(required = false) String fechaReporteHasta,
            @RequestParam(required = false) String tipoDeOrigen,
            @RequestParam(required = false) Long idFuenteProxy,
            @RequestParam String modoDeNavegacion
            
    ) {
        CriteriosInputDTO criterios = coleccionService.obtenerCriteriosInputDTO(categoria, ciudad, municipio, provincia,tipoDeOrigen ,fechaAcontecimientoDesde, fechaAcontecimientoHasta, fechaReporteDesde, fechaReporteHasta);

        List<HechoListadoDTO> hechos = coleccionService.navegarColeccion(id,idFuenteProxy, modoDeNavegacion, criterios);

        if(hechos!=null && !hechos.isEmpty()){
            return hechos;
        }

        return new ArrayList<>();
    }

    // NO PROTEGER
    @GetMapping
    public List<MostrarColeccionOutputDTO> mostrarColecciones() {
        List<MostrarColeccionOutputDTO> colecciones = coleccionService.findAll();

        if(colecciones!=null && !colecciones.isEmpty()){
            return colecciones;
        }
        return new ArrayList<>();
    }

    // NO PROTEGER
    @PostMapping("/colecciones")
    public List<ColeccionEstadisticasDTO> informarColecciones(String fechaLimiteCambioDeContenido){
        List<ColeccionEstadisticasDTO> colecciones = coleccionService.informarColecciones(fechaLimiteCambioDeContenido);

        if(colecciones!=null && !colecciones.isEmpty()){
            return colecciones;
        }
        return new ArrayList<>();
    }

}
