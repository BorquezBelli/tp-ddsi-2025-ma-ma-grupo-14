package dds.ar.utn.proxy.models.dtos.output;


import dds.ar.utn.proxy.models.dtos.external.servicioExternos.MultimediaDTO;
import lombok.Data;

import java.util.List;


@Data
public class HechoOutputDTO {

    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fechaAcontecimiento;
    private String fechaReporte;
    private String id;
    private String tipoDeOrigen;
    private Long idProxy;
    private List<MultimediaDTO> multimedia;
}
