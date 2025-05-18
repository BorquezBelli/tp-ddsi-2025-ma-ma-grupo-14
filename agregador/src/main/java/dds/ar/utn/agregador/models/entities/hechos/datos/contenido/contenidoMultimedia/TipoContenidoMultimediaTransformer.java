package dds.ar.utn.agregador.models.entities.hechos.datos.contenido.contenidoMultimedia;

public class TipoContenidoMultimediaTransformer {
    public static tipoContenidoMultimedia transform(String tipo){
        if(tipo.equals("Video")){
            return tipoContenidoMultimedia.VIDEO;
        }else if(tipo.equals("Foto")){
            return tipoContenidoMultimedia.FOTO;
        }else{
            return tipoContenidoMultimedia.AUDIO;
        }

    }
}
