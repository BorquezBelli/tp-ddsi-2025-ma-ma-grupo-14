package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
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

    @GetMapping("/{handle}/hechos")
    public List<HechoOutputDTO> navegarColeccion(
            @PathVariable String handle,
            @RequestParam String modoDeNavegacion,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            @RequestParam(required = false) String fechaReporteDesde,
            @RequestParam(required = false) String fechaReporteHasta,
            @RequestParam(required = false) Double latitud,
            @RequestParam(required = false) Double longitud
    ) {

        if(latitud == null ^ longitud == null)
            return null; //todo devolver excepcion que se especifico longitud pero no latitud y viceversa

        CriteriosInputDTO criteriosInputDTO = new CriteriosInputDTO(null,categoria,null,null,fechaAcontecimientoDesde,fechaAcontecimientoHasta,fechaReporteDesde,fechaReporteHasta,latitud,longitud);

        return coleccionService.navegarColeccion(handle, modoDeNavegacion, criteriosInputDTO);
    }
}
