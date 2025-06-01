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


    @GetMapping("{nombreFuente}")
    public List<ColeccionOutputDTO> buscarTodasLasColeccionesDe(@PathVariable String nombreMetamapa){return this.coleccionService.buscarTodasLasColeccionesDe(nombreMetamapa);}

    @GetMapping("{nombreMetamapa}/{handle}/hechos")
    public List<HechoOutputDTO> buscarLosHechosDeLaColeccion(@PathVariable String nombreMetamapa, @PathVariable String handle){return this.coleccionService.buscarTodosLosHechosDeLaColeccionDe(nombreMetamapa, handle);}


}
