package dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion;

import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.impl.Curada;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.impl.Irrestricta;
import dds.ar.utn.agregador.models.exceptions.ModoDeNavegacionNoEspecificadoException;

public enum ModoDeNavegacion {
    CURADA,
    IRRESTRICTA;

    public IModoDeNavegacion crearModo(){
        switch (this){
            case CURADA:
                return new Curada();
            case IRRESTRICTA:
                return new Irrestricta();
            default:
                throw new ModoDeNavegacionNoEspecificadoException("El modo de navegacion no fue especificado correctamente");
        }
    }
}
