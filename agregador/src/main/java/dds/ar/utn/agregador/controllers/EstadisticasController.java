package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.models.dto.externals.outputs.ColeccionEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.externals.outputs.SolicitudEstadisticasDTO;
import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForColeccionScheduler;
import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForEstadisticasController;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForEstadisticasController;
import dds.ar.utn.agregador.services.solicitudes.ISolicitudDeEliminacionServiceForEstadisticasController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @PostMapping("/hechos")
    public List<HechoEstadisticasDTO> informarHechos(String fechaLimiteActualizacion){
        return hechoServiceForEstadisticasController.informarHechos(fechaLimiteActualizacion);
    }

    @PostMapping("/solicitudesDeEliminacion")
    public List<SolicitudEstadisticasDTO> informarSolicitudes(String fechaLimiteActualizacion ){
        return solicitudDeEliminacionServiceForEstadisticasController.informarSolicitudesDeEliminacion(fechaLimiteActualizacion);
    }

    @PostMapping("/colecciones")
    public List<ColeccionEstadisticasDTO> informarColecciones(String fechaLimiteCambioDeContenido){
        return coleccionServiceForEstadisticasController.informarColecciones(fechaLimiteCambioDeContenido);
    }
}
