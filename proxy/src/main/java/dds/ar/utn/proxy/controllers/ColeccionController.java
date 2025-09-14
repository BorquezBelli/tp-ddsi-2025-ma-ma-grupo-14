package dds.ar.utn.proxy.controllers;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionMetamapaDTO;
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


    @GetMapping("/coleccionesVacias")
    public List<ColeccionOutputDTO> buscarTodasLasColecciones(){return this.coleccionService.buscarTodasLasColecciones();}


    @GetMapping("/cambioDeContenido")
    public List<ColeccionMetamapaDTO> buscarTodasLasColecccionesActualizadas(@RequestBody String fechaActualizacion){
        return this.coleccionService.buscarTodasLasColeccionesActualizadas(fechaActualizacion);}

    @DeleteMapping("/{id}")
    public void eliminarColeccion(@PathVariable String id){
        this.coleccionService.eliminarColeccion(id);
    }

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
            @RequestParam String modoDeNavegacion
    ){
        //Ya se que esta mal porq es de dominio pero facilita.
        Filtro filtro = Filtro.of(titulo,descripcion,categoria,latitud,longitud,etiquetas,ciudad,municipio,provincia,fechaAcontecimientoDesde,fechaAcontecimientoHasta,fechaReporteDesde,fechaReporteHasta,tipoDeOrigen);
        return coleccionService.navegarColeccion(id, modoDeNavegacion,filtro);
    }

    //TODO
}
