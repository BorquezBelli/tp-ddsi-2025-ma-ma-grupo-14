package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.CrearColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarColeccionOutputDTO;
import dds.ar.utn.agregador.models.exceptions.CoordenadaIncompletaException;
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

        //todo devolver excepcion que se especifico longitud pero no latitud y viceversa

        //todo tirar excepcion de: se debe proporcionar por lo menos 1 criterio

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

    @PostMapping ("/{id}/{idFuente}")
    public void agregarOrigen(@PathVariable String id, @PathVariable Long idFuente) {
        coleccionService.agregarFuente(id,idFuente);
    }

    @DeleteMapping("/{id}/{idFuente}")
    public void quitarOrigen(@PathVariable String id,@PathVariable Long idFuente) {
        coleccionService.quitarFuente(id,idFuente);
    }
}
