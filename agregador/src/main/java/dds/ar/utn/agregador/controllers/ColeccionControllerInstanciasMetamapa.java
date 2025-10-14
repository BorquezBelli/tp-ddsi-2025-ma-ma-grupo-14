package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.externals.outputs.ColeccionEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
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
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String descripcion,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) Double latitud,
            @RequestParam(required = false) Double longitud,
            @RequestParam(value = "etiqueta", required = false) Set<String> etiquetas,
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
        CriteriosInputDTO criteriosInputDTO = new CriteriosInputDTO();
        if(titulo!=null)
            criteriosInputDTO.setTitulo(titulo);
        if(descripcion!=null)
            criteriosInputDTO.setDescripcion(descripcion);
        if(categoria!=null)
            criteriosInputDTO.setCategoria(categoria);
        if(latitud !=null && longitud !=null){
            criteriosInputDTO.setLatitud(latitud);
            criteriosInputDTO.setLongitud(latitud);
        }
        if(latitud == null ^ longitud == null)
            throw new CoordenadaIncompletaException("La coordenada pasada no esta completa.");
        if (etiquetas != null && !etiquetas.isEmpty())
            criteriosInputDTO.setEtiquetas(etiquetas);
        if (ciudad != null)
            criteriosInputDTO.setCiudad(ciudad);
        if (municipio != null)
            criteriosInputDTO.setMunicipio(municipio);
        if (provincia != null)
            criteriosInputDTO.setProvincia(provincia);
        if (tipoDeOrigen != null)
            criteriosInputDTO.setTipoDeOrigen(tipoDeOrigen);
        if (fechaAcontecimientoDesde != null)
            criteriosInputDTO.setFechaAcontecimientoDesde(fechaAcontecimientoDesde);
        if (fechaAcontecimientoHasta != null)
            criteriosInputDTO.setFechaAcontecimientoHasta(fechaAcontecimientoHasta);
        if (fechaReporteDesde != null)
            criteriosInputDTO.setFechaReporteDesde(fechaReporteDesde);
        if (fechaReporteHasta != null)
            criteriosInputDTO.setFechaReporteHasta(fechaReporteHasta);

        return coleccionService.navegarColeccion(id,idFuenteProxy, modoDeNavegacion, criteriosInputDTO);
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
