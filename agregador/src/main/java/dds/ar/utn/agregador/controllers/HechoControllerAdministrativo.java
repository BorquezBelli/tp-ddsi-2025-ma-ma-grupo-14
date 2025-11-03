package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.PaginaColeccionesDTO;
import dds.ar.utn.agregador.models.dto.outputs.PaginaHechosDTO;
import dds.ar.utn.agregador.services.colecciones.IColeccionService;
import dds.ar.utn.agregador.services.hechos.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/hechos")
public class HechoControllerAdministrativo {

    @Autowired
    private IHechoService hechoService;

    private int tamanioPaginaHechos = 100;

    @GetMapping
    public PaginaHechosDTO findAll(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String provincia,
            @RequestParam(required = false) String municipio,
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            @RequestParam(required = false) String fechaReporteDesde,
            @RequestParam(required = false) String fechaReporteHasta,
            @RequestParam(required = false) String origen,
            @RequestParam(defaultValue = "0") int page
    ) {

        CriteriosInputDTO criterios = hechoService.obtenerCriteriosInputDTO(categoria, ciudad, municipio, provincia,origen ,fechaAcontecimientoDesde, fechaAcontecimientoHasta, fechaReporteDesde, fechaReporteHasta);

        List<HechoOutputDTO> hechos =  hechoService.buscarTodosLosHechosActuales(criterios,null);

        int cantidadDeHechos = hechos.size();

        int totalPaginas = (int) Math.ceil((double) cantidadDeHechos / tamanioPaginaHechos);

        if(page<1){//si envian un nro negativo, devolvemos 1era pagina
            page = 1;
        }

        if(page>totalPaginas){//si envian un nro enorme, devolvemos ultima pagina
            page = totalPaginas;
        }

        int desde = (page-1)*tamanioPaginaHechos;

        int hasta = Math.min(desde+tamanioPaginaHechos, cantidadDeHechos);

        List <HechoOutputDTO> hechosAEnviar= hechos.subList(desde, hasta);

        return PaginaHechosDTO.of(hechosAEnviar, page, totalPaginas);

    }

    @PutMapping("/{id}/etiquetas")
    public void etiquetar(@PathVariable String id, @RequestBody EtiquetaInputDTO etiquetaOutputDTO) {
        hechoService.etiquetar(id, etiquetaOutputDTO);
    }

    @GetMapping("/{id}")
    public HechoOutputDTO findById(@PathVariable String id, @RequestParam(required = false) Long idFuenteProxy) {
        return hechoService.buscarHechoDTOPorId(id,idFuenteProxy);
    }

}