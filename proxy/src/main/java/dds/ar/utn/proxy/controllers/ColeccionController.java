package dds.ar.utn.proxy.controllers;

import dds.ar.utn.proxy.models.dtos.output.ColeccionOutputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.services.IColeccionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("proxy/colecciones")
public class ColeccionController {

    private final IColeccionService coleccionService;

    public ColeccionController(IColeccionService coleccionService){
        this.coleccionService = coleccionService;
    }


    @GetMapping("{ID_Fuente}")
    public List<ColeccionOutputDTO> buscarTodasLasColeccionesDe(@PathVariable String idFuente){return this.coleccionService.buscarTodasLasColeccionesDe(idFuente);}

    @GetMapping("{ID_Fuente}/colecciones/{handle}/hechos")
    public List<HechoOutputDTO> buscarLosHechosDeLaColeccion(@PathVariable String idFuente, @PathVariable String handle){return this.coleccionService.buscarTodosLosHechosDeLaColeccionDe(idFuente, handle);}


}
