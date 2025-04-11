package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;

@Getter
public class CaracteristicaDescripcion  implements ICaracteristica {
    String descripcion;

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return descripcion.equals(unHecho.getDescripcion());
    }
}
