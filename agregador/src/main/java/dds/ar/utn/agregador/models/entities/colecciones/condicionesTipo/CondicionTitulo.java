package dds.ar.utn.agregador.models.entities.colecciones.condicionesTipo;



import dds.ar.utn.agregador.models.entities.colecciones.ICondicion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import lombok.Getter;

@Getter

public class CondicionTitulo implements ICondicion {
    private final String titulo;

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return unHecho.getTitulo().equals(titulo);
    }

    public CondicionTitulo(String titulo) {
        this.titulo = titulo;
    }
}
