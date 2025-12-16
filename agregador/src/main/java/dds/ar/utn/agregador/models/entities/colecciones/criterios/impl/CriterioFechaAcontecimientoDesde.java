package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity  @DiscriminatorValue("fecha_acontecimiento_desde")
public class CriterioFechaAcontecimientoDesde extends Criterio {

    @Column(name = "fecha_acontecimiento_desde")
    private LocalDateTime fechaAcontecimiento;

    @Override
    public boolean esCumplidoPor(Hecho unHecho) {
        if(unHecho.getFechaAcontecimiento() != null){
            return fechaAcontecimiento.isBefore(unHecho.getFechaAcontecimiento());
        }
        return false;
    }

    @Override
    public String getQueryParamValue() {
        return fechaAcontecimiento.toString();
    }

    @Override
    public String getQueryParamName() {
        return "fecha_acontecimiento_desde";
    }
}
