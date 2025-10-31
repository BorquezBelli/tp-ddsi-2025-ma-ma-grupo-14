package dds.ar.utn.agregador.models.entities.colecciones.criterios;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.impl.*;
import dds.ar.utn.agregador.models.entities.hechos.contenido.*;
import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.TipoDeOrigen;


import java.time.LocalDateTime;

public class CriterioFactory {

    public static CriterioTitulo crearCriterioTitulo(String titulo){
        return new CriterioTitulo(titulo);
    }

    public static CriterioDescripcion crearCriterioDescripcion(String descripcion){
        return new CriterioDescripcion(descripcion);
    }

    public static CriterioCategoria crearCriterioCategoria(Categoria categoria){
        return new CriterioCategoria(categoria);
    }

    public static CriterioCoordenada crearCriterioCoordenada(Coordenada coordenada){
        return new CriterioCoordenada(coordenada);
    }

    public static CriterioEtiqueta crearCriterioEtiqueta(Etiqueta etiqueta){
        return new CriterioEtiqueta(etiqueta);
    }

    public static CriterioLocalidad crearCriterioLocalidad(Localidad localidad){
        return new CriterioLocalidad(localidad);
    }

    public static CriterioMunicipio crearCriterioMunicipio(Municipio municipio){
        return new CriterioMunicipio(municipio);
    }

    public static CriterioProvincia crearCriterioProvincia(Provincia provincia){
        return new CriterioProvincia(provincia);
    }

    public static CriterioFechaAcontecimientoDesde crearCriterioFechaAcontecimientoDesde(LocalDateTime fechaAcontecimiento){
        return new CriterioFechaAcontecimientoDesde(fechaAcontecimiento);
    }

    public static CriterioFechaAcontecimientoHasta crearCriterioFechaAcontecimientoHasta(LocalDateTime fechaAcontecimiento){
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