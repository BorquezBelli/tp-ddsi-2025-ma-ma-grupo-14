package dds.ar.utn.agregador.models.entities.colecciones.condicionesTipo;

import dds.ar.utn.agregador.models.entities.colecciones.ICondicion;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import lombok.Getter;

@Getter

public class CondicionUbicacion implements ICondicion {
    private final Ubicacion ubicacion;

    public CondicionUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public boolean esCumplidaPor(Hecho hecho) {
        return hecho.getUbicacion().esElMismoLugarQue(ubicacion);
    }
}
