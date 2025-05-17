package dds.ar.utn.agregador.models.entities.hechos;

import dds.ar.utn.agregador.models.entities.hechos.origen.Origen;

public class IDGenerator {

    public static String generateID(Long id, Origen origen){
            switch(origen){
                case FuenteProxy -> {
                    return String.format("p%s",Long.toString(id));
                }case FuenteDinamica -> {
                    return String.format("d%s",Long.toString(id));
                }case FuenteEstatica -> {
                    return String.format("e%s",Long.toString(id));
                }default ->{
                    return String.format("m%s",Long.toString(id));
                }
            }
    }
}
