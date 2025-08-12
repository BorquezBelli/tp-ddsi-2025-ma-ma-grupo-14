package dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion;

import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.impl.Curada;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.impl.Irrestricta;
import dds.ar.utn.agregador.models.exceptions.ModoDeNavegacionNoEspecificadoException;

public enum ModoDeNavegacion {
    CURADA,
    IRRESTRICTA;

    public IModoDeNavegacion crearModo(){
        return switch (this) {
            case CURADA -> new Curada();
            case IRRESTRICTA -> new Irrestricta();
            default ->
                    throw new ModoDeNavegacionNoEspecificadoException("El modo de navegacion no fue especificado correctamente");
        };
    }
}
