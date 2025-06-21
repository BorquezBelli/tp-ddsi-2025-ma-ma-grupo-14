package dds.ar.utn.agregador.models.entities.colecciones;

import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioCategoria;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioDescripcion;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioEtiqueta;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioOrigen;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioTitulo;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioUbicacion;
import dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo.CriterioIntervaloDeTiempo;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.origenes.Origen;
import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;


import java.time.LocalDate;

public class CriterioFactory {

    public static CriterioCategoria crearCriterioCategoria(Categoria categoria){
        return new CriterioCategoria(categoria);
    }

    public static CriterioDescripcion crearCriterioDescripcion(String descripcion){
        return new CriterioDescripcion(descripcion);
    }

    public static CriterioEtiqueta crearCriterioEtiqueta(Etiqueta etiqueta){
        return new CriterioEtiqueta(etiqueta);
    }

    public static CriterioOrigen crearCriterioOrigen(Origen origen){
        return new CriterioOrigen(origen);
    }

    public static CriterioTitulo crearCriterioTitulo(String titulo){
        return new CriterioTitulo(titulo);
    }

    public static CriterioUbicacion crearCriterioUbicacion(Ubicacion ubicacion){
        return new CriterioUbicacion(ubicacion);
    }

    public static CriterioIntervaloDeTiempo crearCriterioIntervaloDeTiempo(LocalDate fechaBase, LocalDate fechaFinal){
        return new CriterioIntervaloDeTiempo(fechaBase,fechaFinal);
    }

}