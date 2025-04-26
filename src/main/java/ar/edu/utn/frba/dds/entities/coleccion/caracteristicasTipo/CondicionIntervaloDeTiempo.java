package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICondicion;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;

import java.time.LocalDate;

public class CondicionIntervaloDeTiempo implements ICondicion {
    LocalDate fechaBase;
    LocalDate fechaFinal;

    public CondicionIntervaloDeTiempo(LocalDate fechaBase, LocalDate fechaFinal) {
        this.fechaBase = fechaBase;
        this.fechaFinal = fechaFinal;
    }

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        LocalDate fechaHecho = unHecho.getFecha();

        return fechaHecho.isAfter(fechaBase) && fechaHecho.isBefore(fechaFinal);
    }
}
