package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name="criterios_fecha_reporte_hasta")
public class CriterioFechaReporteHasta extends Criterio {

    @Column(name = "fecha_reporte")
    LocalDateTime fechaReporte;

    public CriterioFechaReporteHasta(LocalDateTime fechaReporte) {
        this.fechaReporte = fechaReporte;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho) {
        return fechaReporte.isAfter(unHecho.getFechaReporte());
    }
}
