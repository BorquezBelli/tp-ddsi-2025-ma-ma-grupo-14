package dds.ar.utn.agregador.models.entities.hechos;

import dds.ar.utn.agregador.models.entities.colecciones.ICondicion;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.MetaInfo;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.Contribuyente;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.datos.HechoData;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Hecho {

    @Setter private HechoData data;
    private MetaInfo metaInfo; //inmutable

    //Hacemos esta separacion porque es una buena organizacion de codigo y agrupacion de datos
    //los que son de contenido y los que son metainformacion
    //ademas la metainformacion no se modifica

    public static Hecho of(HechoData data,MetaInfo metaInfo) {
        return builder().data(data).metaInfo(metaInfo).build();
    }

    // metodos auxiliares
    public boolean cumple(ICondicion condicion) {
        return condicion.esCumplidaPor(this);
    }

    // metodos de pasamanos

    //pasamanos para datos
    public String getTitulo() {
        return data.getTitulo();
    }
    public void setTitulo(String titulo){
        data.setTitulo(titulo);
    }
    //------------------------------------------------
    public String getDescripcion() {
        return data.getDescripcion();
    }
    public void setDescripcion(String descripcion){
        data.setDescripcion(descripcion);
    }
    //------------------------------------------------
    public Categoria getCategoria() {
        return data.getCategoria();
    }
    public void setCategoria(Categoria categoria){
        data.setCategoria(categoria);
    }
    //------------------------------------------------
    public Ubicacion getUbicacion() {
        return data.getUbicacion();
    }
    public void setUbicacion(Ubicacion ubicacion){
        data.setUbicacion(ubicacion);
    }
    //------------------------------------------------
    public LocalDate getFecha() {
        return data.getFecha();
    }
    public void setFecha(LocalDate fecha){
        data.setFecha(fecha);
    }
    //------------------------------------------------
    public ContenidoMultimedia getContenidoMultimedia() {return data.getContenidoMultimedia();}
    public void setContenidoMultimedia(ContenidoMultimedia contenidoMultimedia){data.setContenidoMultimedia(contenidoMultimedia);}

    //-------------------------------------------------------------------------------------------------------------------------------------

    //pasamanos para metadatos
    public Set<Etiqueta> getEtiquetas(){
        return metaInfo.getEtiquetas();
    }
    public void agregarEtiqueta(Etiqueta etiqueta){
        metaInfo.add(etiqueta);
    }
    //---------------------------------------------------
    public boolean getEliminado(){return metaInfo.getEliminado();}
    public void setEliminado(boolean eliminado) {metaInfo.setEliminado(eliminado);}
    //--------------------------------------------------
    public LocalDate getFechaDeCreacion() {return metaInfo.getFechaDeCreacion();}
    public void setFechaDeCreacion(LocalDate fechaDeCreacion){metaInfo.setFechaDeCreacion(fechaDeCreacion);}
    //--------------------------------------------------
    public Contribuyente getContribuyente(){return metaInfo.getContribuyente();}
    public void setContribuyente(Contribuyente contribuyente){metaInfo.setContribuyente(contribuyente);}
    //--------------------------------------------------
    public Origen getOrigen(){return metaInfo.getOrigen();}
    //--------------------------------------------------
    public String getId(){return metaInfo.getId();}


}

