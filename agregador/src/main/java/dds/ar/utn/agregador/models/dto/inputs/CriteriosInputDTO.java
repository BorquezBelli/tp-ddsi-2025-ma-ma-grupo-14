package dds.ar.utn.agregador.models.dto.inputs;

//SE USA PARA
//CREAR COLECCION
//ESTABLECER CRITERIOS EN UNA COLECCION
//NAVEGAR COLECCION CON FILTROS

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CriteriosInputDTO {
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private Set<String> etiquetas;
    private String ciudad;
    private String municipio;
    private String provincia;
    private String fechaAcontecimientoDesde;
    private String fechaAcontecimientoHasta;
    private String fechaReporteDesde;
    private String fechaReporteHasta;
    private String tipoDeOrigen;
}
