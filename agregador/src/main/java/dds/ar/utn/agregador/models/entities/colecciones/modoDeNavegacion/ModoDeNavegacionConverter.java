package dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion;

import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.impl.Curada;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.impl.Irrestricta;

public class ModoDeNavegacionConverter {

    public static IModoDeNavegacion obtenerModoDeNavegacion(ModoDeNavegacion modoDeNavegacion) {
        return switch (modoDeNavegacion) {
            case CURADA -> new Curada();
            case IRRESTRICTA -> new Irrestricta();
        };
    }
}
