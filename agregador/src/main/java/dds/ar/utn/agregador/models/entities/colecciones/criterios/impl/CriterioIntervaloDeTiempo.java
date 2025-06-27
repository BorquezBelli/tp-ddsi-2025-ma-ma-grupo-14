package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class CriterioIntervaloDeTiempo implements ICriterio {
    private final LocalDate fechaBase;
    private final LocalDate fechaFinal;

    public CriterioIntervaloDeTiempo(LocalDate fechaBase, LocalDate fechaFinal) {
        this.fechaBase = fechaBase;
        this.fechaFinal = fechaFinal;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        LocalDate fechaHecho = unHecho.getFecha();

        return fechaHecho.isAfter(fechaBase) && fechaHecho.isBefore(fechaFinal);
    }
}
