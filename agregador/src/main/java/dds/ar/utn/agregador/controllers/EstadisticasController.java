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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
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

    // NO PROTEGER
    @GetMapping("/hechos")
    public List<HechoEstadisticasDTO> informarHechos(
            @RequestParam String fechaLimiteActualizacion) {

        List<HechoEstadisticasDTO> hechos = hechoServiceForEstadisticasController
                .informarHechos(fechaLimiteActualizacion);

        if (hechos != null && !hechos.isEmpty()) {
            return hechos;
        }
        return new ArrayList<>();
    }

    // NO PROTEGER
    @GetMapping("/solicitudesDeEliminacion")
    public List<SolicitudEstadisticasDTO> informarSolicitudes(
            @RequestParam String fechaLimiteActualizacion) {

        List<SolicitudEstadisticasDTO> solicitudes = solicitudDeEliminacionServiceForEstadisticasController
                .informarSolicitudesDeEliminacion(fechaLimiteActualizacion);

        if (solicitudes != null && !solicitudes.isEmpty()) {
            return solicitudes;
        }
        return new ArrayList<>();
    }
    // NO PROTEGER
    @PostMapping("/colecciones")  // ← lo dejé como POST porque así lo tenías
    public List<ColeccionEstadisticasDTO> informarColecciones(
            @RequestParam String fechaLimiteCambioDeContenido) {

        List<ColeccionEstadisticasDTO> colecciones = coleccionServiceForEstadisticasController
                .informarColecciones(fechaLimiteCambioDeContenido);

        if (colecciones != null && !colecciones.isEmpty()) {
            return colecciones;
        }
        return new ArrayList<>();
    }

}
