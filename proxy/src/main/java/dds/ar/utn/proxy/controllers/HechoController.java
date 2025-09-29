package dds.ar.utn.proxy.controllers;

import dds.ar.utn.proxy.models.dtos.input.HechoAChequearConsensoDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.services.IHechoService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping(value = "/proxy/hechos", produces = MediaType.APPLICATION_JSON_VALUE)
public class HechoController {

    private final IHechoService hechoService;

    public HechoController(IHechoService hechoService){
        this.hechoService = hechoService;
    }



    @GetMapping("/{id}")
    public HechoOutputDTO buscarHecho(@PathVariable String id){return this.hechoService.buscarHecho(id);}

    @GetMapping("activos")
    public List<HechoOutputDTO> buscarTodosNoEliminados(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) String municipio,
            @RequestParam(required = false) String provincia,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            @RequestParam(required = false) String fechaReporteDesde,
            @RequestParam(required = false) String fechaReporteHasta,
            @RequestParam(required = false) String tipoDeOrigen,
            @RequestParam(required = false) Set<String> consensos) //Los consensos los recibimos para que el agregador no tenga que calcular los consensos de OTROS metamapa
    {
        //Ya se que esta mal porq es de dominio pero facilita.
        Filtro filtro = Filtro.of(categoria,ciudad,municipio,provincia,fechaAcontecimientoDesde,fechaAcontecimientoHasta,fechaReporteDesde,fechaReporteHasta,tipoDeOrigen);
        return this.hechoService.buscarTodosLosHechosDeMetamapa(filtro);}

    @GetMapping("/actualizados")
    public List<HechoOutputDTO> buscarTodosLosActualizados(@RequestBody String fecha){return this.hechoService.buscarTodosLosActualizadosEn(fecha);}

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id){this.hechoService.eliminar(id);}

    @GetMapping("/consensuado")//TODO ver como lo tienen en agregador
    public boolean esConsensuado(@RequestBody HechoAChequearConsensoDTO hechoAChequearConsensoDTO){
        return hechoService.esConsensuado(hechoAChequearConsensoDTO);
    }

    @GetMapping("/actualizables")
    public List<HechoOutputDTO> buscarTodosLosActualizables(){return this.hechoService.buscarTodosLosActualizables();}

}
