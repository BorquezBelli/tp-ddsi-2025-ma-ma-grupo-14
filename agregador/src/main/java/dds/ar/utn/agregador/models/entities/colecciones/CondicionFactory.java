package dds.ar.utn.agregador.models.entities.colecciones;

import dds.ar.utn.agregador.models.entities.colecciones.condicionesTipo.*;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Ubicacion;


import java.time.LocalDate;

public class CondicionFactory {

    public static CondicionCategoria crearCondicionCategoria(Categoria categoria){
        return new CondicionCategoria(categoria);
    }

    public static CondicionDescripcion crearCondicionDescripcion(String descripcion){
        return new CondicionDescripcion(descripcion);
    }

    public static CondicionEtiqueta crearCondicionEtiqueta(Etiqueta etiqueta){
        return new CondicionEtiqueta(etiqueta);
    }

    public static CondicionOrigen crearCondicionOrigen(Origen origen){
            return new CondicionOrigen(origen);
    }
    public static CondicionTitulo crearCondicionTitulo(String titulo){
            return new CondicionTitulo(titulo);
    }
    public static CondicionUbicacion crearCondicionUbicacion(Ubicacion ubicacion){
            return new CondicionUbicacion(ubicacion);
    }

    public static CondicionIntervaloDeTiempo crearCondicionIntervaloDeTiempo(LocalDate fechaBase, LocalDate fechaFinal){
            return new CondicionIntervaloDeTiempo(fechaBase,fechaFinal);
    }


}
