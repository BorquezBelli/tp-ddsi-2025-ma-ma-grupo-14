package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import java.time.LocalDate;


public class CriterioFechaAcontecimientoDesde implements ICriterio {

    LocalDate fechaAcontecimiento;

    public CriterioFechaAcontecimientoDesde(LocalDate fechaAcontecimiento) {
        this.fechaAcontecimiento = fechaAcontecimiento;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho) {
        return fechaAcontecimiento.isBefore(unHecho.getFechaAcontecimiento());
    }
}
