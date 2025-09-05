package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CrearColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarColeccionOutputDTO;
import dds.ar.utn.agregador.services.colecciones.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/administrativa/colecciones")
public class ColeccionControllerAdministrativo {

    @Autowired
    private IColeccionService coleccionService;

    @GetMapping
    public List<MostrarColeccionOutputDTO> mostrarColecciones() {
        return coleccionService.findAll();
    }

    @GetMapping("/{id}")
    public ColeccionOutputDTO findById(@PathVariable String id, @RequestParam(required = false) Long idFuenteProxy) {
        return coleccionService.findById(id,idFuenteProxy); //para qué es este endpoint?
    }

    @PutMapping()
    public MostrarColeccionOutputDTO crearColeccion(@RequestBody CrearColeccionInputDTO) {
        return coleccionService.crear(CrearColeccionInputDTO);
    }

    @DeleteMapping("/{id}")
    public void eliminarColeccion(@PathVariable String id,  @RequestParam(required = false) Long idFuenteProxy) {
        coleccionService.eliminar(id,idFuenteProxy);
    }

    @GetMapping("/{id}/hechos")
    public List<HechoOutputDTO> navegarColeccion(
            @PathVariable String id,
            @RequestParam(required = false) Long idFuenteProxy,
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
            @RequestParam(required = false) Double longitud,
            @RequestParam(required = false) String provincia,
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) String municipio,
            @RequestParam(required = false) String pais
    ) {

        if(latitud == null ^ longitud == null)
            return null; //todo devolver excepcion que se especifico longitud pero no latitud y viceversa

        CriteriosInputDTO criteriosInputDTO = new CriteriosInputDTO(); // todo como llegan los datos

        return coleccionService.navegarColeccion(id, modoDeNavegacion, criteriosInputDTO);
    }

    @PatchMapping("/{id}/criterios")
    public void establecerCriterios(
            @PathVariable String id,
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

        CriteriosInputDTO criteriosInputDTO = new CriteriosInputDTO();

        coleccionService.establecerCriteriosDePertenencia(id,criteriosInputDTO);
    }

    @PostMapping ("/{id}/consensos/{idConsenso}")
    public void agregarConsenso(@PathVariable String id, @PathVariable String idConsenso) {
        coleccionService.agregarConsenso(id,idConsenso);
    }

    @DeleteMapping("/{id}/consensos/{idConsenso}")
    public void quitarConsenso(@PathVariable String id,@PathVariable String idConsenso) {
        coleccionService.quitarConsenso(id,idConsenso);
    }

    @PostMapping ("/{id}/{idOrigen}")
    public void agregarOrigen(@PathVariable String id, @PathVariable String idOrigen) {
        coleccionService.agregarOrigen(id,idOrigen);
    }

    @DeleteMapping("/{id}/{idOrigen}")
    public void quitarOrigen(@PathVariable String id,@PathVariable String idOrigen) {
        coleccionService.quitarOrigen(id,idOrigen);
    }
}
