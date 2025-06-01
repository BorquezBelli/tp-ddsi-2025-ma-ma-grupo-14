package dds.ar.utn.agregador.models.entities.colecciones.condicionesTipo;

import dds.ar.utn.agregador.models.entities.colecciones.ICondicion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.Getter;

@Getter
public class CondicionDescripcion implements ICondicion {
    private final String descripcion;

    public CondicionDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return unHecho.getDescripcion().equals(descripcion);
    }
}
