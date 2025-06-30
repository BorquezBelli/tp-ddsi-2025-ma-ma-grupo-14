package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CriterioFechaReporteDesde implements ICriterio {

    LocalDateTime fechaReporte;

    public CriterioFechaReporteDesde(LocalDateTime fechaReporte) {
        this.fechaReporte = fechaReporte;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho) {
        return fechaReporte.isAfter(unHecho.getFechaReporte());
    }
}
