package dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen;

public class OriginTransformer {

    public static Origen transform(String origen){
        if(origen.equals("Estática")){
                return Origen.FuenteEstatica;
        }else if(origen.equals("Dinámica")){
            return Origen.FuenteDinamica;
        }else if(origen.equals("Proxy")){
            return Origen.FuenteProxy;
        }else{
            return Origen.Manual;
        }

    }
}
