package dds.ar.utn.agregador.models.entities.colecciones.condicionesTipo;


import dds.ar.utn.agregador.models.entities.colecciones.ICondicion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import lombok.Getter;

@Getter

public class CondicionOrigen implements ICondicion {
    private final Origen origen;

    public CondicionOrigen(Origen origen) {
        this.origen = origen;
    }

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return unHecho.getOrigen().equals(origen);
    }
}