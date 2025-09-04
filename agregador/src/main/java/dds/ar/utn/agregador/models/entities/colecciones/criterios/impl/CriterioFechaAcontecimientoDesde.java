package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;


@Entity
@Table(name="criterios_fecha_acontecimiento_desde")
public class CriterioFechaAcontecimientoDesde extends Criterio {

    @Column(name = "fecha_acontecimiento")
    LocalDate fechaAcontecimiento;

    public CriterioFechaAcontecimientoDesde(LocalDate fechaAcontecimiento) {
        this.fechaAcontecimiento = fechaAcontecimiento;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho) {
        return fechaAcontecimiento.isBefore(unHecho.getFechaAcontecimiento());
    }
}
