package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;


import ar.edu.utn.frba.dds.entities.coleccion.ICondicion;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.Origen;
import lombok.Getter;

@Getter

public class CondicionOrigen implements ICondicion {
    Origen origen;

    public CondicionOrigen(Origen origen) {
        this.origen = origen;
    }

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return unHecho.getOrigen().equals(origen);
    }
}