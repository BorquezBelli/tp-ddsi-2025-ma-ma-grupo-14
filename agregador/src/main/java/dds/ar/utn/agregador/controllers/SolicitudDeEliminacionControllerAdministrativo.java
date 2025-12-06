package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.EvaluacionDeHechoDTO;
import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarSolicitudOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.PaginaSolicitudesDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.services.solicitudes.ISolicitudDeEliminacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/solicitudesDeEliminacion")
public class SolicitudDeEliminacionControllerAdministrativo {

    @Autowired
    private ISolicitudDeEliminacionService solicitudDeEliminacionService;

    private final int tamanioPaginaSolicitudes = 6 ;
    //se puede tener un seeder de solicitudes
    @PostMapping
    public SolicitudOutputDTO crear(@RequestBody SolicitudInputDTO solicitudInputDTO) {
        return solicitudDeEliminacionService.crear(solicitudInputDTO);
    }

    @GetMapping
    public PaginaSolicitudesDTO mostrarSolicitudesPaginadas(@RequestParam(defaultValue="1") int pagina){

        List<MostrarSolicitudOutputDTO> todas = solicitudDeEliminacionService.findAll();

        if(todas!=null && !todas.isEmpty()){
            int totalSolicitudes = todas.size();
            int totalPaginas = (int) Math.ceil((double) totalSolicitudes / tamanioPaginaSolicitudes);
            if(pagina<1)
                pagina = 1;
            if(pagina>totalPaginas)
                pagina = totalPaginas;
            int desde = (pagina-1)*tamanioPaginaSolicitudes;
            int hasta = Math.min(desde+tamanioPaginaSolicitudes, totalSolicitudes);

            List<MostrarSolicitudOutputDTO> solicitudesAEnviar= todas.subList(desde, hasta);
            return PaginaSolicitudesDTO.of(solicitudesAEnviar, pagina, totalPaginas);

        }

        return PaginaSolicitudesDTO.of(new ArrayList<>(),0,0);


    }

    @PutMapping("/{id}")
    public SolicitudOutputDTO evaluar(@PathVariable Long id, @RequestBody EvaluacionDeHechoDTO evaluacionDeHechoDTO) {
        solicitudDeEliminacionService.evaluar(id,evaluacionDeHechoDTO.getEvaluacion(),evaluacionDeHechoDTO.getNombreEvaluador());
        return solicitudDeEliminacionService.findById(id);
    }

    @GetMapping("/{id}")
    public SolicitudOutputDTO findById(@PathVariable Long id) {
        return solicitudDeEliminacionService.findById(id);
    }
}