package dds.ar.utn.agregador.models.entities.colecciones.criterios;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.impl.*;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.origenes.Origen;
import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;
import dds.ar.utn.agregador.models.entities.origenes.TipoDeOrigen;


import java.time.LocalDate;
import java.time.LocalDateTime;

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

    public static CriterioTitulo crearCriterioTitulo(String titulo){
        return new CriterioTitulo(titulo);
    }

    public static CriterioUbicacion crearCriterioUbicacion(Ubicacion ubicacion){
        return new CriterioUbicacion(ubicacion);
    }


    public static CriterioFechaAcontecimientoDesde crearCriterioFechaAcontecimientoDesde(LocalDate fechaAcontecimiento){
        return new CriterioFechaAcontecimientoDesde(fechaAcontecimiento);
    }

    public static CriterioFechaAcontecimientoHasta crearCriterioFechaAcontecimientoHasta(LocalDate fechaAcontecimiento){
        return new CriterioFechaAcontecimientoHasta(fechaAcontecimiento);
    }

    public static CriterioFechaReporteDesde crearCriterioFechaReporteDesde(LocalDateTime fechaReporte){
        return new CriterioFechaReporteDesde(fechaReporte);
    }

    public static CriterioFechaReporteHasta crearCriterioFechaReporteHasta(LocalDateTime fechaReporte){
        return new CriterioFechaReporteHasta(fechaReporte);
    }

    public static CriterioTipoDeOrigen crearCriterioTipoDeOrigen(TipoDeOrigen tipoOrigen){
        return new CriterioTipoDeOrigen(tipoOrigen);
    }
}