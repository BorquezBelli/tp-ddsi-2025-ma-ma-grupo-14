package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity  @DiscriminatorValue("fecha_reporte_desde")
public class CriterioFechaReporteDesde extends Criterio {

    @Column(name = "fecha_reporte_desde")
    private LocalDateTime fechaReporte;

    @Override
    public boolean esCumplidoPor(Hecho unHecho) {
        if(unHecho.getFechaReporte() != null)
            return fechaReporte.isBefore(unHecho.getFechaReporte());
        return false;
    }

    @Override
    public String getQueryParamValue() {
        return fechaReporte.toString();
    }

    @Override
    public String getQueryParamName() {
        return "fecha_reporte_desde";
    }
}
