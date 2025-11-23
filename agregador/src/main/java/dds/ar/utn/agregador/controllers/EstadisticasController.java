package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.externals.outputs.ColeccionEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.externals.outputs.SolicitudEstadisticasDTO;
import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForColeccionScheduler;
import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForEstadisticasController;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForEstadisticasController;
import dds.ar.utn.agregador.services.solicitudes.ISolicitudDeEliminacionServiceForEstadisticasController;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estadisticas")
public class EstadisticasController {

    @Autowired
    private IColeccionServiceForEstadisticasController coleccionServiceForEstadisticasController;

    @Autowired
    private IHechoServiceForEstadisticasController hechoServiceForEstadisticasController;

    @Autowired
    private ISolicitudDeEliminacionServiceForEstadisticasController solicitudDeEliminacionServiceForEstadisticasController;

    @GetMapping("/hechos")
    public List<HechoEstadisticasDTO> informarHechos(@RequestParam String fechaLimiteActualizacion){
        return hechoServiceForEstadisticasController.informarHechos(fechaLimiteActualizacion);
    }

    @GetMapping("/solicitudesDeEliminacion")
    public List<SolicitudEstadisticasDTO> informarSolicitudes(@RequestParam String fechaLimiteActualizacion ){
        return solicitudDeEliminacionServiceForEstadisticasController.informarSolicitudesDeEliminacion(fechaLimiteActualizacion);
    }

    @GetMapping("/colecciones")
    public List<ColeccionEstadisticasDTO> informarColecciones(@RequestParam String fechaLimiteCambioDeContenido){
        return coleccionServiceForEstadisticasController.informarColecciones(fechaLimiteCambioDeContenido);
    }
}
