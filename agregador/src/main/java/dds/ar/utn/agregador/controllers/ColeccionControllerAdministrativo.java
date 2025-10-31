package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.*;
import dds.ar.utn.agregador.services.colecciones.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/colecciones")
public class ColeccionControllerAdministrativo {

    @Autowired
    private IColeccionService coleccionService;

    private int tamanioPaginaColeccion = 100;
    private int tamanioPaginaHechos = 100;

    @GetMapping
    public PaginaColeccionesDTO mostrarColeccionesPaginadas(@RequestParam(defaultValue="1") int pagina) {

        List<MostrarColeccionOutputDTO> todas = coleccionService.findAll();

        int totalColecciones = todas.size();

        int totalPaginas = (int) Math.ceil((double) totalColecciones / tamanioPaginaColeccion);

        if(pagina<1){//si envian un nro negativo, devolvemos 1era pagina
            pagina = 1;
        }

        if(pagina>totalPaginas){//si envian un nro enorme, devolvemos ultima pagina
            pagina = totalPaginas;
        }

        int desde = (pagina-1)*tamanioPaginaColeccion;

        int hasta = Math.min(desde+tamanioPaginaColeccion, totalColecciones);

        List <MostrarColeccionOutputDTO> coleccionesAEnviar= todas.subList(desde, hasta);

        return PaginaColeccionesDTO.of(coleccionesAEnviar, pagina, totalPaginas);
    }


    @GetMapping("/{id}")
    public ColeccionOutputDTO findById(@PathVariable String id, @RequestParam(required = false) Long idFuenteProxy) {
        return coleccionService.findById(id,idFuenteProxy); //para qué es este endpoint?
    }

    @PostMapping()
    public MostrarColeccionOutputDTO crearColeccion(@RequestBody ColeccionInputDTO coleccionInputDTO) {
        return coleccionService.crear(coleccionInputDTO);
    }

    @PostMapping()
    public MostrarColeccionOutputDTO editarColeccion(@RequestBody ColeccionInputDTO coleccionInputDTO) {
        return coleccionService.editar(coleccionInputDTO);
    }

    @DeleteMapping("/{id}")
    public void eliminarColeccion(@PathVariable String id,  @RequestParam(required = false) Long idFuenteProxy) {
        coleccionService.eliminar(id,idFuenteProxy);
    }

    @GetMapping("/{id}/hechos")
    public PaginaHechosDTO navegarColeccion(
            @PathVariable String id,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String localidad,
            @RequestParam(required = false) String municipio,
            @RequestParam(required = false) String provincia,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            @RequestParam(required = false) String fechaReporteDesde,
            @RequestParam(required = false) String fechaReporteHasta,
            @RequestParam(required = false) String tipoDeOrigen,
            @RequestParam(required = false) Long idFuenteProxy,
            @RequestParam String modoDeNavegacion,
            @RequestParam(defaultValue="1") int pagina
    ) {
        CriteriosInputDTO criterios = coleccionService.obtenerCriteriosInputDTO(categoria, localidad, municipio, provincia,tipoDeOrigen ,fechaAcontecimientoDesde, fechaAcontecimientoHasta, fechaReporteDesde, fechaReporteHasta);

        List<HechoOutputDTO> hechos = coleccionService.navegarColeccion(id,idFuenteProxy, modoDeNavegacion, criterios);

        int cantidadDeHechos = hechos.size();

        int totalPaginas = (int) Math.ceil((double) cantidadDeHechos / tamanioPaginaHechos);

        if(pagina<1){//si envian un nro negativo, devolvemos 1era pagina
            pagina = 1;
        }

        if(pagina>totalPaginas){//si envian un nro enorme, devolvemos ultima pagina
            pagina = totalPaginas;
        }

        int desde = (pagina-1)*tamanioPaginaColeccion;

        int hasta = Math.min(desde+tamanioPaginaColeccion, cantidadDeHechos);

        List <HechoOutputDTO> hechosAEnviar= hechos.subList(desde, hasta);

        return PaginaHechosDTO.of(hechosAEnviar, pagina, totalPaginas);

    }

    @PatchMapping("/{id}/criterios")
    public void establecerCriterios(@PathVariable String id, @RequestBody CriteriosInputDTO criterios) {
        coleccionService.establecerCriteriosDePertenencia(id,criterios);
    }


    @PostMapping ("/{id}/{idFuente}")
    public void agregarOrigen(@PathVariable String id, @PathVariable Long idFuente) {
        coleccionService.agregarFuente(id,idFuente);
    }

    @DeleteMapping("/{id}/{idFuente}")
    public void quitarOrigen(@PathVariable String id,@PathVariable Long idFuente) {
        coleccionService.quitarFuente(id,idFuente);
    }
}
