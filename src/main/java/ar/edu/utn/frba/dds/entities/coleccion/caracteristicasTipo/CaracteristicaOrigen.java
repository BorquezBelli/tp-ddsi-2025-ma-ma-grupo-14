package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.Origen;
import lombok.Getter;

@Getter

public class CaracteristicaOrigen implements ICaracteristica {
    Origen origen;

    public CaracteristicaOrigen(Origen origen) {
        this.origen = origen;
    }

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return unHecho.esDeOrigen(origen);
    }
}
