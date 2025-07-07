package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.ICriterioInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.NavegarColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.services.colecciones.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/colecciones")
public class ColeccionController {

    @Autowired
    private IColeccionService coleccionService;

    @GetMapping
    public List<ColeccionOutputDTO> mostrarColecciones() {
        return coleccionService.findAll();
    }

    @GetMapping("/{handle}")
    public ColeccionOutputDTO findByHandle(@PathVariable String handle) {
        return coleccionService.findByHandle(handle);
    }

    @PutMapping()
    public ColeccionOutputDTO crearColeccion(
            @RequestBody ColeccionInputDTO coleccionInputDTO,
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String descripcion,
            @RequestParam(value = "etiqueta", required = false) Set<String> etiquetas,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            @RequestParam(required = false) String fechaReporteDesde,
            @RequestParam(required = false) String fechaReporteHasta,
            @RequestParam(required = false) Double latitud,
            @RequestParam(required = false) Double longitud
    ){

        if(latitud == null ^ longitud == null)
            return null; //todo devolver excepcion que se especifico longitud pero no latitud y viceversa

        CriteriosInputDTO criteriosInputDTO = new CriteriosInputDTO(titulo,categoria,descripcion,etiquetas,fechaAcontecimientoDesde,fechaAcontecimientoHasta,fechaReporteDesde,fechaReporteHasta,latitud,longitud);

        return coleccionService.crear(coleccionInputDTO,criteriosInputDTO);
    }

    @DeleteMapping("/{handle}")
    public void eliminarColeccion(@PathVariable String handle) {
        coleccionService.eliminar(handle);
    }

    @GetMapping("/{handle}/hechos")
    public List<HechoOutputDTO> navegarColeccion(
            @PathVariable String handle,
            @RequestParam String modoDeNavegacion,
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String descripcion,
            @RequestParam(value = "etiqueta", required = false) Set<String> etiquetas,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            @RequestParam(required = false) String fechaReporteDesde,
            @RequestParam(required = false) String fechaReporteHasta,
            @RequestParam(required = false) Double latitud,
            @RequestParam(required = false) Double longitud
    ) {

        if(latitud == null ^ longitud == null)
            return null; //todo devolver excepcion que se especifico longitud pero no latitud y viceversa

        CriteriosInputDTO criteriosInputDTO = new CriteriosInputDTO(titulo,categoria,descripcion,etiquetas,fechaAcontecimientoDesde,fechaAcontecimientoHasta,fechaReporteDesde,fechaReporteHasta,latitud,longitud);

        return coleccionService.navegarColeccion(handle, modoDeNavegacion, criteriosInputDTO);
    }

    @PatchMapping("/{handle}/criterios")
    public void establecerCriterios(
            @PathVariable String handle,
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String descripcion,
            @RequestParam(value = "etiqueta", required = false) Set<String> etiquetas,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            @RequestParam(required = false) String fechaReporteDesde,
            @RequestParam(required = false) String fechaReporteHasta,
            @RequestParam(required = false) Double latitud,
            @RequestParam(required = false) Double longitud
    ) {

        if(latitud == null ^ longitud == null)
            return; //todo devolver excepcion que se especifico longitud pero no latitud y viceversa

        if(titulo == null && categoria == null && descripcion == null && etiquetas == null && fechaAcontecimientoDesde == null && fechaAcontecimientoHasta == null && fechaReporteDesde == null && fechaReporteHasta == null && latitud == null && longitud == null)
            return ;//todo tirar excepcion de: se debe proporcionar por lo menos 1 criterio

        CriteriosInputDTO criteriosInputDTO = new CriteriosInputDTO(titulo,categoria,descripcion,etiquetas,fechaAcontecimientoDesde,fechaAcontecimientoHasta,fechaReporteDesde,fechaReporteHasta,latitud,longitud);

        coleccionService.establecerCriteriosDePertenencia(handle,criteriosInputDTO);
    }

    @PostMapping ("/{handle}/consensos/{idConsenso}")
    public void agregarConsenso(@PathVariable String handle, @PathVariable String idConsenso) {
        coleccionService.agregarConsenso(handle,idConsenso);
    }

    @DeleteMapping("/{handle}/consensos/{idConsenso}")
    public void quitarConsenso(@PathVariable String handle,@PathVariable String idConsenso) {
        coleccionService.quitarConsenso(handle,idConsenso);
    }

    @PostMapping ("/{handle}/consensos/{idOrigen}")
    public void agregarOrigen(@PathVariable String handle, @PathVariable String idOrigen) {
        coleccionService.agregarOrigen(handle,idOrigen);
    }

    @DeleteMapping("/{handle}/consensos/{idOrigen}")
    public void quitarOrigen(@PathVariable String handle,@PathVariable String idOrigen) {
        coleccionService.quitarOrigen(handle,idOrigen);
    }
}
