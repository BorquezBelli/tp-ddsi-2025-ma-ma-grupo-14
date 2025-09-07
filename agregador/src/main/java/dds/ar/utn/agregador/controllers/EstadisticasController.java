package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForColeccionScheduler;
import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForEstadisticasController;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForEstadisticasController;
import dds.ar.utn.agregador.services.solicitudes.ISolicitudDeEliminacionServiceForEstadisticasController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estadisticas")
public class EstadisticasController {

    @Autowired
    private IColeccionServiceForEstadisticasController coleccionServiceForEstadisticasController;

    @Autowired
    private IHechoServiceForEstadisticasController hechoServiceForEstadisticasController;

    @Autowired
    private ISolicitudDeEliminacionServiceForEstadisticasController solicitudDeEliminacionServiceForEstadisticasController;

    public List<HechoEstadisticasDTO>
}
