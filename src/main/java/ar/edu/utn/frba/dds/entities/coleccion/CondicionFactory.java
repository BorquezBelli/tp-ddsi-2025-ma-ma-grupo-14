package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo.*;
import ar.edu.utn.frba.dds.entities.hecho.Categoria;
import ar.edu.utn.frba.dds.entities.hecho.Etiqueta;
import ar.edu.utn.frba.dds.entities.hecho.Origen;
import ar.edu.utn.frba.dds.entities.hecho.Ubicacion;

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

    public static CondicionFecha crearCondicionFecha(LocalDate fecha){
        return new CondicionFecha(fecha);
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
