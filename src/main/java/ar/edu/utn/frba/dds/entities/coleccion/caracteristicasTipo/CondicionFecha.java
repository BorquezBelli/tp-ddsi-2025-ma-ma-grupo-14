package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICondicion;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;

import java.time.LocalDate;

import lombok.Getter;

@Getter
public class CondicionFecha implements ICondicion {
    LocalDate fecha;

    public CondicionFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return this.fecha.equals(unHecho.getFecha());
    }

}