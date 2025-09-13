package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.CrearColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarColeccionOutputDTO;
import dds.ar.utn.agregador.models.exceptions.NoSePasaronCriteriosException;
import dds.ar.utn.agregador.services.colecciones.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;


import java.time.LocalDateTime;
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
    public MostrarColeccionOutputDTO crearColeccion(@RequestBody CrearColeccionInputDTO crearColeccionInputDTO) {
        return coleccionService.crear(crearColeccionInputDTO);
    }

    @DeleteMapping("/{id}")
    public void eliminarColeccion(@PathVariable String id,  @RequestParam(required = false) Long idFuenteProxy) {
        coleccionService.eliminar(id,idFuenteProxy);
    }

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
        CriteriosInputDTO criterios = coleccionService.obtenerCriteriosInputDTO(titulo, descripcion, categoria, latitud, longitud, etiquetas, ciudad, municipio, provincia, fechaAcontecimientoDesde, fechaAcontecimientoHasta, fechaReporteDesde, fechaReporteHasta, tipoDeOrigen);

        return coleccionService.navegarColeccion(id,idFuenteProxy, modoDeNavegacion, criterios);
    }

    @PatchMapping("/{id}/criterios")
    public void establecerCriterios(@PathVariable String id, @RequestBody CriteriosInputDTO criterios) {
        coleccionService.establecerCriteriosDePertenencia(id,criterios);
    }

    @PostMapping ("/{id}/consensos/{idConsenso}")
    public void agregarConsenso(@PathVariable String id, @PathVariable String idConsenso) {
        coleccionService.agregarConsenso(id,idConsenso);
    }

    @DeleteMapping("/{id}/consensos/{idConsenso}")
    public void quitarConsenso(@PathVariable String id,@PathVariable String idConsenso) {
        coleccionService.quitarConsenso(id,idConsenso);
    }

    @PostMapping ("/{id}/{idFuente}")
    public void agregarOrigen(@PathVariable String id, @PathVariable Long idFuente) {
        coleccionService.agregarFuente(id,idFuente);
    }

    @DeleteMapping("/{id}/{idFuente}")
    public void quitarOrigen(@PathVariable String id,@PathVariable Long idFuente) {
        coleccionService.quitarFuente(id,idFuente);
    }
}
