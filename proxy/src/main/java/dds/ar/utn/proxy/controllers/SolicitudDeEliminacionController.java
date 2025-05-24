package dds.ar.utn.proxy.controllers;

import dds.ar.utn.proxy.models.dtos.input.SolicitudDeEliminacionInputDTO;
import dds.ar.utn.proxy.models.dtos.output.SolicitudDeEliminacionOutputDTO;
import dds.ar.utn.proxy.services.ISolicitudDeEliminacionService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/proxy/solicitudDeEliminacion")
public class SolicitudDeEliminacionController {

    private final ISolicitudDeEliminacionService solicitudDeEliminacionService;

    public SolicitudDeEliminacionController(ISolicitudDeEliminacionService solicitudDeEliminacionService){
        this.solicitudDeEliminacionService = solicitudDeEliminacionService;
    }

    //No se si devuelve boolean o no eso se nos dira en proximas entregas me imagino, hago esto para ya tener una idea de como va a ser
    @PutMapping
    public SolicitudDeEliminacionOutputDTO enviarSolicitud(@RequestBody SolicitudDeEliminacionInputDTO solicitudInputDTO) {
        return solicitudDeEliminacionService.enviarSolicitud(solicitudInputDTO);
    }
}
