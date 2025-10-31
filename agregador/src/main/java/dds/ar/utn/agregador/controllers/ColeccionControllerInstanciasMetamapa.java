package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.externals.outputs.ColeccionEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarColeccionOutputDTO;
import dds.ar.utn.agregador.models.exceptions.CoordenadaIncompletaException;
import dds.ar.utn.agregador.services.colecciones.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/metamapa/colecciones")
public class ColeccionControllerInstanciasMetamapa {

    @Autowired
    private IColeccionService coleccionService;

    @GetMapping("/{id}/hechos")
    public List<HechoOutputDTO> navegarColeccion(
            @PathVariable String id,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String localidad,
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
        CriteriosInputDTO criterios = coleccionService.obtenerCriteriosInputDTO(categoria, localidad, municipio, provincia,tipoDeOrigen ,fechaAcontecimientoDesde, fechaAcontecimientoHasta, fechaReporteDesde, fechaReporteHasta);

        return coleccionService.navegarColeccion(id,idFuenteProxy, modoDeNavegacion, criterios);
    }

    @GetMapping
    public List<MostrarColeccionOutputDTO> mostrarColecciones() {
        return coleccionService.findAll();
    }

    @PostMapping("/colecciones")
    public List<ColeccionEstadisticasDTO> informarColecciones(String fechaLimiteCambioDeContenido){
        return coleccionService.informarColecciones(fechaLimiteCambioDeContenido);
    }

}
