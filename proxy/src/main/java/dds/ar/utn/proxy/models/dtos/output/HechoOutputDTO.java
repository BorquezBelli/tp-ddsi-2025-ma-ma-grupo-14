package dds.ar.utn.proxy.models.dtos.output;


import dds.ar.utn.proxy.models.dtos.external.servicioExternos.MultimediaDTO;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;


@Data
public class HechoOutputDTO {

    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String provincia;
    private String municipio;
    private String ciudad;
    private String fechaAcontecimiento;
    private String fechaReporte;
    private List<MultimediaDTO> contenidoMultimediaDTO = new ArrayList<MultimediaDTO>();
    private String tipoDeOrigen;
    private Long idProxy;

}
