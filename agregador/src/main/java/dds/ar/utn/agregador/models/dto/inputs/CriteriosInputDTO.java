package dds.ar.utn.agregador.models.dto.inputs;

//SE USA PARA
//CREAR COLECCION
//ESTABLECER CRITERIOS EN UNA COLECCION
//NAVEGAR COLECCION CON FILTROS

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Set;
@Data
@AllArgsConstructor
public class CriteriosInputDTO {
    String titulo;
    String categoria;
    String descripcion;
    Set<String> etiquetas;
    String fechaAcontecimientoDesde;
    String fechaAcontecimientoHasta;
    String fechaReporteDesde;
    String fechaReporteHasta;
    Double latitud;
    Double longitud;
}
