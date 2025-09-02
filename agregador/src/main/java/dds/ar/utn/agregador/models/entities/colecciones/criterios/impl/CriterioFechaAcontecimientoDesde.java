package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import java.time.LocalDate;


public class CriterioFechaAcontecimientoDesde extends Criterio {

    LocalDate fechaAcontecimiento;

    public CriterioFechaAcontecimientoDesde(LocalDate fechaAcontecimiento) {
        this.fechaAcontecimiento = fechaAcontecimiento;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho) {
        return fechaAcontecimiento.isBefore(unHecho.getFechaAcontecimiento());
    }
}
