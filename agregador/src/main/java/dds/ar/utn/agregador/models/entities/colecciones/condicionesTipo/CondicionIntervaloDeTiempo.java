package dds.ar.utn.agregador.models.entities.colecciones.condicionesTipo;

import dds.ar.utn.agregador.models.entities.colecciones.ICondicion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import java.time.LocalDate;

public class CondicionIntervaloDeTiempo implements ICondicion {
    private final LocalDate fechaBase;
    private final LocalDate fechaFinal;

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
