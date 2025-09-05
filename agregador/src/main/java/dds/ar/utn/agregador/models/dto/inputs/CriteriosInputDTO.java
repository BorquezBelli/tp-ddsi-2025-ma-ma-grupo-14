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
    private List<String> consensosDeseados;
    private List<String> categoria;
    private List<String> etiquetas;
    private String fechaAcontecimientoDesde;
    private String fechaAcontecimientoHasta;
    private String fechaReporteDesde;
    private String fechaReporteHasta;
    private String provincia;
    private String municipio;
    private String ciudad;
    private String titulo;
    private String descripcion;
    private Double latitud;
    private Double longitud;
}
