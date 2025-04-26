package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICondicion;
import ar.edu.utn.frba.dds.entities.hecho.Ubicacion;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;

import lombok.Getter;

@Getter

public class CondicionUbicacion implements ICondicion {
    Ubicacion ubicacion;

    public CondicionUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public boolean esCumplidaPor(Hecho hecho) {
        return hecho.getUbicacion().esElMismoLugarQue(ubicacion);
    }
}
