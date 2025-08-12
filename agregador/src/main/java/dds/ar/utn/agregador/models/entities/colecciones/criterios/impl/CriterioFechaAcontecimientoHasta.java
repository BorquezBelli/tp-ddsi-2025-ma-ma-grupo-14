package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import java.time.LocalDate;

public class CriterioFechaAcontecimientoHasta implements ICriterio {

    LocalDate fechaAcontecimiento;

    public CriterioFechaAcontecimientoHasta(LocalDate fechaAcontecimiento) {
        this.fechaAcontecimiento = fechaAcontecimiento;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho) {
        return fechaAcontecimiento.isAfter(unHecho.getFechaAcontecimiento());
    }
}
