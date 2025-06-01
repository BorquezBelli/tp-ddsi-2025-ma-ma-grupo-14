package dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen;

public class OriginTransformer {

    public static Origen transform(char origen){
        if(origen == 'e'){
                return Origen.FuenteEstatica;
        }else if(origen == 'd'){
            return Origen.FuenteDinamica;
        }else if(origen == 'p'){
            return Origen.FuenteProxy;
        }else if(origen == 'm'){
            return Origen.Manual;
        }else{
            return null;
        }

    }

    public static char transform(Origen origen){
        switch(origen){
            case FuenteEstatica -> {
                return 'e';
            }case FuenteDinamica ->{
                return 'd';
            }case FuenteProxy -> {
                return 'p';
            }case Manual -> {
                return 'm';
            }default -> {
                return 'x';
            }
        }

    }
}
