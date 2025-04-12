package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;
import ar.edu.utn.frba.dds.entities.hecho.Ubicacion;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;

import lombok.Getter;

@Getter

public class CaracteristicaUbicacion  implements ICaracteristica {
    Ubicacion ubicacion;
    @Override
    public boolean esCumplidaPor(Hecho hecho) {
        Ubicacion ubicacionHecho = hecho.getUbicacion();
        return ubicacion.getLatitud().equalsIgnoreCase(hecho.getUbicacion().getLatitud()) &&
               ubicacion.getLatitud().equalsIgnoreCase(hecho.getUbicacion().getLongitud());
    }
}
