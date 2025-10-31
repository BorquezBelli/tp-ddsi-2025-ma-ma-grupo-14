package dds.ar.utn.agregador.models.dto.inputs;

//SE USA PARA
//CREAR COLECCION
//ESTABLECER CRITERIOS EN UNA COLECCION
//NAVEGAR COLECCION CON FILTROS

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.Set;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CriteriosInputDTO {
    private String categoria;
    private String localidad;
    private String municipio;
    private String provincia;
    private String fechaAcontecimientoDesde;
    private String fechaAcontecimientoHasta;
    private String fechaReporteDesde;
    private String fechaReporteHasta;
    private String tipoDeOrigen;
}
