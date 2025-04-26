package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICondicion;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import lombok.Getter;

@Getter
public class CondicionDescripcion implements ICondicion {
    String descripcion;

    public CondicionDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return this.descripcion.equals(unHecho.getDescripcion());
    }
}
