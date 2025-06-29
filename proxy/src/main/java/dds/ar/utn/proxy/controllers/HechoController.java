package dds.ar.utn.proxy.controllers;

import dds.ar.utn.proxy.models.dtos.input.HechoAChequearConsensoDTO;
import dds.ar.utn.proxy.models.dtos.input.HechosConsensuadosDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.services.IHechoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("proxy/hechos")
public class HechoController {

    private final IHechoService hechoService;

    public HechoController(IHechoService hechoService){
        this.hechoService = hechoService;
    }


    @GetMapping
    public List<HechoOutputDTO> buscarTodos(){return this.hechoService.buscarTodosLosHechos();}

    @DeleteMapping("/{id}")
    public HechoOutputDTO eliminar(@PathVariable Long id){return this.hechoService.eliminar(id);}

    @GetMapping("/filtered/{nombreFuente}")
    public List<HechoOutputDTO> buscarTodosFiltrando(
            @PathVariable String nombreFuente,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fecha_reporte_desde,
            @RequestParam(required = false) String fecha_reporte_hasta,
            @RequestParam(required = false) String fecha_acontecimiento_desde,
            @RequestParam(required = false) String fecha_acontecimiento_hasta,
            @RequestParam(required = false) String ubicacion){
        return this.hechoService.buscarTodosLosHechosFiltrando(
                nombreFuente,
                categoria,
                fecha_reporte_desde,
                fecha_reporte_hasta,
                fecha_acontecimiento_desde,
                fecha_acontecimiento_hasta,
                ubicacion);
    }

    @GetMapping("/{tipoDeFuente}")
    public List<HechoOutputDTO> buscarTodosLosHechosDe(@PathVariable String tipoDeFuente){return hechoService.buscarTodosLosHechosDe(tipoDeFuente);}

    @GetMapping("/{tipoDeFuente}/{idFuente}")
    public List<HechoOutputDTO> buscarTodosLosHechosDeLaFuente(@PathVariable String tipoDeFuente, @PathVariable String idFuente){
        return hechoService.buscarTodosLosHechosDeLaFuente(tipoDeFuente, idFuente);
    }

    @GetMapping("/consenso")//PREGUNTAR A LOS DE AGREGADOR QUE ESPERAN QUE LES LLEGUE
    public boolean etiquetarHecho(@RequestBody HechosConsensuadosDTO hechosConsensuados){
        return hechoService.agregarConsenso(hechosConsensuados.getListaHechosConsensuadosDTO());
    }

    @GetMapping("/consensuado")//TODO ver como lo tienen en agregador
    public boolean esConsensuado(@RequestBody HechoAChequearConsensoDTO hechoAChequearConsensoDTO){
        return hechoService.esConsensuado(hechoAChequearConsensoDTO);
    }

}
