package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;

import java.time.LocalDate;

public class CaracteristicaIntervaloDeTiempo implements ICaracteristica{
    LocalDate fechaBase;
    LocalDate fechaFinal;

    public CaracteristicaIntervaloDeTiempo(LocalDate fechaBase,LocalDate fechaFinal) {
        this.fechaBase = fechaBase;
        this.fechaFinal = fechaFinal;
    }

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return unHecho.ocurrioEntreFechas(fechaBase,fechaFinal);
    }

}
