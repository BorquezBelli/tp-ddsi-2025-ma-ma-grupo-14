package dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion;

public class ModoDeNavegacionTransformer {
    public static ModoDeNavegacion transform(String modo){
        if(modo.equals("curada")){
            return ModoDeNavegacion.CURADA;
        }else if(modo.equals("irrestricta")){
            return ModoDeNavegacion.IRRESTRICTA;
        }else{
            return null;
        }

    }

    public static String transform(ModoDeNavegacion modo){
        switch(modo){
            case CURADA -> {
                return "curada";
            }case IRRESTRICTA ->{
                return "irrestricta";
            }default -> {
                return null;
            }
        }
    }
}

