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
    public List<ColeccionOutputDTO> buscarTodasLasColeccionesDe(@PathVariable Long ID_Fuente){return this.coleccionService.buscarTodasLasColeccionesDe(ID_Fuente);}

    @GetMapping("{ID_Fuente}/colecciones/{handle}/hechos")
    public List<HechoOutputDTO> buscarLosHechosDeLaColeccion(@PathVariable Long ID_Fuente, @PathVariable String handle){return this.coleccionService.buscarTodosLosHechosDeLaColeccionDe(ID_Fuente, handle);}


}
