package dds.ar.utn.agregador.models.entities.hechos.metaDatos;


import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.OriginTransformer;

public class IDTransformer {

    public static String transformID(IdHecho idHecho) {
            return String.format("%c%s", OriginTransformer.transform(idHecho.getOrigen()),Long.toString(idHecho.getId()));
    }

    public static IdHecho transformID(String id) {
        return IdHecho.of(OriginTransformer.transform(id.charAt(0)),Long.parseLong(id.substring(1)));
    }


}
