package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo.*;
import ar.edu.utn.frba.dds.entities.hecho.Categoria;
import ar.edu.utn.frba.dds.entities.hecho.Etiqueta;
import ar.edu.utn.frba.dds.entities.hecho.Origen;
import ar.edu.utn.frba.dds.entities.hecho.Ubicacion;

import java.time.LocalDate;

public class CaracteristicaFactory {

    public static CaracteristicaCategoria crearCaracteristicaCategoria(Categoria categoria){
        return new CaracteristicaCategoria(categoria);
    }

    public static CaracteristicaDescripcion crearCaracteristicaDescripcion(String descripcion){
        return new CaracteristicaDescripcion(descripcion);
    }

    public static CaracteristicaEtiqueta crearCaracteristicaEtiqueta(Etiqueta etiqueta){
        return new CaracteristicaEtiqueta(etiqueta);
    }

    public static CaracteristicaFecha crearCaracteristicaFecha(LocalDate fecha){
        return new CaracteristicaFecha(fecha);
    }
    public static CaracteristicaOrigen crearCaracteristicaOrigen(Origen origen){
            return new CaracteristicaOrigen(origen);
    }
    public static CaracteristicaTitulo crearCaracteristicaTitulo(String titulo){
            return new CaracteristicaTitulo(titulo);
    }
    public static CaracteristicaUbicacion crearCaracteristicaUbicacion(Ubicacion ubicacion){
            return new CaracteristicaUbicacion(ubicacion);
    }

    public static CaracteristicaIntervaloDeTiempo crearCaracteristicaIntervaloDeTiempo(LocalDate fechaBase,LocalDate fechaFinal){
            return new CaracteristicaIntervaloDeTiempo(fechaBase,fechaFinal);
    }


}
