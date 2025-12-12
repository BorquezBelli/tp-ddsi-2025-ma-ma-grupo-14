package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.impl.*;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ColeccionOutputDTO {

    //revisado

    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private String provincia;
    private String municipio;
    private String ciudad;
    private String fechaAcontecimientoMinima;
    private String fechaAcontecimientoMaxima;
    private String fechaCargaMinima;
    private String fechaCargaMaxima;
    private String tipoDeOrigen;
    private List<Long> fuentes;
    private List<String> consensos;

    public static ColeccionOutputDTO of(Coleccion coleccion) {

        CriterioCategoria criterioCategoria = coleccion.findCriterio(CriterioCategoria.class);
        CriterioFechaAcontecimientoDesde criterioFechaAcontecimientoDesde =  coleccion.findCriterio( CriterioFechaAcontecimientoDesde.class);
        CriterioFechaAcontecimientoHasta criterioFechaAcontecimientoHasta =  coleccion.findCriterio( CriterioFechaAcontecimientoHasta.class);
        CriterioFechaReporteDesde criterioFechaReporteDesde =  coleccion.findCriterio( CriterioFechaReporteDesde.class);
        CriterioFechaReporteHasta criterioFechaReporteHasta =  coleccion.findCriterio(CriterioFechaReporteHasta.class);
        CriterioCiudad criterioCiudad =  coleccion.findCriterio(CriterioCiudad.class);
        CriterioMunicipio criterioMunicipio =  coleccion.findCriterio(CriterioMunicipio.class);
        CriterioProvincia criterioProvincia =  coleccion.findCriterio( CriterioProvincia.class);
        CriterioTipoDeOrigen criterioTipoDeOrigen =  coleccion.findCriterio( CriterioTipoDeOrigen.class);


        return builder()
                .id(coleccion.getId())
                .titulo(coleccion.getTitulo())
                .descripcion(coleccion.getDescripcion())
                .categoria(criterioCategoria != null ? criterioCategoria.getQueryParamValue() : null)
                .provincia(criterioProvincia != null ? criterioProvincia.getQueryParamValue() : null)
                .municipio(criterioMunicipio != null ? criterioMunicipio.getQueryParamValue() : null)
                .ciudad(criterioCiudad != null ? criterioCiudad.getQueryParamValue(): null)
                .fechaAcontecimientoMinima(criterioFechaAcontecimientoDesde != null ? criterioFechaAcontecimientoDesde.getQueryParamValue() : null)
                .fechaAcontecimientoMaxima(criterioFechaAcontecimientoHasta != null ? criterioFechaAcontecimientoHasta.getQueryParamValue(): null)
                .fechaCargaMinima(criterioFechaReporteDesde != null ? criterioFechaReporteDesde.getQueryParamValue() : null)
                .fechaCargaMaxima(criterioFechaReporteHasta != null ? criterioFechaReporteHasta.getQueryParamValue() : null)
                .tipoDeOrigen(criterioTipoDeOrigen != null ? criterioTipoDeOrigen.getQueryParamValue() : null)
                .consensos(coleccion.getConsensosNecesarios().stream().map(Enum::toString).toList()) // nunca es nula, en como mucho
                .fuentes(coleccion.getFuentes().stream().map(Fuente::getId).toList()) // nunca es nula, como mucho esta vacía
                .build();
    }


}
