package dds.ar.utn.proxy.controllers;

import dds.ar.utn.proxy.models.dtos.input.HechoAChequearConsensoDTO;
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



    @GetMapping("/{id}")
    public HechoOutputDTO buscarHecho(@PathVariable String id){return this.hechoService.buscarHecho();}
    //Devuelve UN hecho especifico

    @GetMapping("activos")
    public List<HechoOutputDTO> buscarTodosNoEliminados(){return this.hechoService.buscarTodosLosHechos();}
    //Devuelve la lista de hechos NO eliminados

    @GetMapping("/actualizados")
    public List<HechoOutputDTO> buscarTodosLosActualizados(@RequestBody String fecha){return this.hechoService.buscarTodosLosActualizadosEn(fecha);}

    @DeleteMapping("/{id}")
    public HechoOutputDTO eliminar(@PathVariable String id){return this.hechoService.eliminar(id);}



    @GetMapping("/consensuado")//TODO ver como lo tienen en agregador
    public boolean esConsensuado(@RequestBody HechoAChequearConsensoDTO hechoAChequearConsensoDTO){
        return hechoService.esConsensuado(hechoAChequearConsensoDTO);
    }

}
