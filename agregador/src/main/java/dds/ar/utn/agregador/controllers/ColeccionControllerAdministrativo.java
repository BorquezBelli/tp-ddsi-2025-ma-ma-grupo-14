package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.*;
import dds.ar.utn.agregador.services.colecciones.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/colecciones")
public class ColeccionControllerAdministrativo {

    @Autowired
    private IColeccionService coleccionService;

    private int tamanioPaginaColeccion = 100;
    private int tamanioPaginaHechos = 100;


    // NO PROTEGER
    @GetMapping
    public PaginaColeccionesDTO mostrarColeccionesPaginadas(@RequestParam(defaultValue="1") int pagina) {


        List<MostrarColeccionOutputDTO> todas = coleccionService.findAll();

        if (todas != null &&  !todas.isEmpty()) {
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

        return PaginaColeccionesDTO.of(new ArrayList<>(), 0, 0);

    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ColeccionOutputDTO findById(@PathVariable String id, @RequestParam(required = false) Long idFuenteProxy) {
        return coleccionService.findById(id); // hecho para mostrar datos de la coleccion al formulario
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/new")
    public void crearColeccion(@RequestBody ColeccionInputDTO coleccionInputDTO) {
        coleccionService.crear(coleccionInputDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public void editarColeccion(@PathVariable String id, @RequestBody ColeccionInputDTO coleccionInputDTO) {
        coleccionService.editar(id,coleccionInputDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void eliminarColeccion(@PathVariable String id,  @RequestParam(required = false) Long idFuenteProxy) {
        coleccionService.eliminar(id,idFuenteProxy);
    }

    // NO PROTEGER
    @GetMapping("/{id}/hechos")
    public PaginaHechosDTO navegarColeccion(
            @PathVariable String id,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) String municipio,
            @RequestParam(required = false) String provincia,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            @RequestParam(required = false) String fechaReporteDesde,
            @RequestParam(required = false) String fechaReporteHasta,
            @RequestParam(required = false) String tipoDeOrigen,
            @RequestParam(required = false) Long idFuenteProxy,
            @RequestParam(defaultValue="IRRESTRICTA") String modoDeNavegacion,
            @RequestParam(defaultValue="1") int pagina
    ) {
        CriteriosInputDTO criterios = coleccionService.obtenerCriteriosInputDTO(categoria, ciudad, municipio, provincia,tipoDeOrigen ,fechaAcontecimientoDesde, fechaAcontecimientoHasta, fechaReporteDesde, fechaReporteHasta);

        List<HechoListadoDTO> hechos = coleccionService.navegarColeccion(id,idFuenteProxy, modoDeNavegacion, criterios);

        if(hechos != null && !hechos.isEmpty()){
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

            List <HechoListadoDTO> hechosAEnviar= hechos.subList(desde, hasta);

            return PaginaHechosDTO.of(hechosAEnviar, pagina, totalPaginas);
        }

        return PaginaHechosDTO.of(new ArrayList<>(),0,0);


    }

    //NO PROTEGER
    @GetMapping("/destacadas")
    public List<MostrarColeccionOutputDTO> findDestacadas(){
        return coleccionService.findAllDestacadas();
    }
}
