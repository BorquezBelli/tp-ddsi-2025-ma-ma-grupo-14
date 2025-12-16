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
@Entity  @DiscriminatorValue("fecha_acontecimiento_hasta")
public class CriterioFechaAcontecimientoHasta extends Criterio {

    @Column(name = "fecha_acontecimiento_hasta")
    private LocalDateTime fechaAcontecimiento;

    @Override
    public boolean esCumplidoPor(Hecho unHecho) {
        if (unHecho.getFechaAcontecimiento() != null){
            return fechaAcontecimiento.isAfter(unHecho.getFechaAcontecimiento());
        }
        return false;

    }

    @Override
    public String getQueryParamValue() {
        return this.fechaAcontecimiento.toString();
    }

    @Override
    public String getQueryParamName() {
        return "fecha_acontecimiento_hasta";
    }
}
