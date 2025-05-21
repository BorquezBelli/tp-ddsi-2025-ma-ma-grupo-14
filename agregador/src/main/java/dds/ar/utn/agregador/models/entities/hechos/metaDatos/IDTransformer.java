package dds.ar.utn.agregador.models.entities.hechos.metaDatos;


import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.OriginTransformer;

public class IDTransformer {

    public static String transformID(IdHecho idHecho) {
            return String.format("%c%s", OriginTransformer.transform(idHecho.getOrigen()),Long.toString(idHecho.getId()));
    }

    public static IdHecho transformID(String idAlfanumerico) {
        return IdHecho.of(OriginTransformer.transform(idAlfanumerico.charAt(0)),Long.parseLong(idAlfanumerico.substring(1)));
    }


}
