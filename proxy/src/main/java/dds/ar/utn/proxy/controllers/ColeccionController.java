package dds.ar.utn.proxy.controllers;

import dds.ar.utn.proxy.models.dtos.output.ColeccionOutputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.services.IColeccionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("proxy/colecciones")
public class ColeccionController {

    private final IColeccionService coleccionService;

    public ColeccionController(IColeccionService coleccionService){
        this.coleccionService = coleccionService;
    }

    //MODIFICAR EL COLECCION OUTPUT DTO!!!!!!!!!!!

    @GetMapping
    public List<ColeccionOutputDTO> buscarTodasLasColecciones(){return this.coleccionService.buscarTodasLasColecciones();}
    //TODO

    /**
     *En esta funcion se piden TODAS las colecciones de metamapa. Las coleccinoes "Vacias", es decir, las colecciones que son simplemente
     * (ID, titulo, descripcion)
     *
     */

    @GetMapping("/cambioDeContenido")
    public List<ColeccionOutputDTO> buscarTodasLasColecccionesActualizadas(@RequestBody String fechaActualizacion){
        return this.coleccionService.buscarTodasLasColeccionesActualizadas(fechaActualizacion);}
    //TODO
    /**
     * En esta funcion se piden TODAS las colecciones que se hayan actualizado en X tiempo
     */

    @DeleteMapping("/{id}")
    public void eliminarColeccion(@PathVariable String id){
        this.coleccionService.eliminarColeccion(id);
    }
    //TODO marcar como eliminada la coleccion

    @GetMapping("/{id}")
    public List<HechoOutputDTO> navegarColeccion(
            @PathVariable String id,
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String descripcion,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String latitud,
            @RequestParam(required = false) String longitud,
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
    ){
        //Ya se que esta mal porq es de dominio pero facilita.
        Filtro filtro = Filtro.of(titulo,descripcion,categoria,latitud,longitud,etiquetas,ciudad,municipio,provincia,fechaAcontecimientoDesde,fechaAcontecimientoHasta,fechaReporteDesde,fechaReporteHasta,tipoDeOrigen);
        return coleccionService.navegarColeccion(id,idFuenteProxy, modoDeNavegacion,filtro);
    }
    //PEDIRLE A METAMAPA A

}
