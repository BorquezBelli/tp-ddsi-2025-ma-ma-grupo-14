package dds.ar.utn.agregador.models.dto.inputs;

import lombok.Data;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Data
public class ColeccionInputDTO {

    private String titulo;
    private String descripcion;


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
    private Double latitud;
    private Double longitud;
}
