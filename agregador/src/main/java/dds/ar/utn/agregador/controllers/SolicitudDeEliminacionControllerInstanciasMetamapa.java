package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.services.solicitudes.ISolicitudDeEliminacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/metamapa/solicitudesDeEliminacion")
public class SolicitudDeEliminacionControllerInstanciasMetamapa {

    @Autowired
    private ISolicitudDeEliminacionService solicitudDeEliminacionService;

    //se puede tener un seeder de solicitudes
    @PutMapping
    public SolicitudOutputDTO crear(@RequestBody SolicitudInputDTO solicitudInputDTO) {
        return solicitudDeEliminacionService.crear(solicitudInputDTO);
    }

}