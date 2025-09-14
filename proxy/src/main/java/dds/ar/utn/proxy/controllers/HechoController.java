package dds.ar.utn.proxy.controllers;

import dds.ar.utn.proxy.models.dtos.input.HechoAChequearConsensoDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.services.IHechoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("proxy/hechos")
public class HechoController {

    private final IHechoService hechoService;

    public HechoController(IHechoService hechoService){
        this.hechoService = hechoService;
    }



    @GetMapping("/{id}")
    public HechoOutputDTO buscarHecho(@PathVariable String id){return this.hechoService.buscarHecho(id);}
    //Devuelve UN hecho especifico

    @GetMapping("activos")
    public List<HechoOutputDTO> buscarTodosNoEliminados(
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
            @RequestParam(required = false) Set<String> consensos)
    {return this.hechoService.buscarTodosLosHechosDeMetamapa();}
    //Devuelve la lista de hechos NO eliminados

    @GetMapping("/actualizados")
    public List<HechoOutputDTO> buscarTodosLosActualizados(@RequestBody String fecha){return this.hechoService.buscarTodosLosActualizadosEn(fecha);}

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id){this.hechoService.eliminar(id);}

    @GetMapping("/consensuado")//TODO ver como lo tienen en agregador
    public boolean esConsensuado(@RequestBody HechoAChequearConsensoDTO hechoAChequearConsensoDTO){
        return hechoService.esConsensuado(hechoAChequearConsensoDTO);
    }

    @GetMapping("/hechos/actualizables")
    public List<HechoOutputDTO> buscarTodosLosActualizables(){return this.hechoService.buscarTodosLosActualizables();}

}
