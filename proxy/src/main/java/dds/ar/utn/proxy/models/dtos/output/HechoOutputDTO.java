package dds.ar.utn.proxy.models.dtos.output;


import dds.ar.utn.proxy.models.dtos.external.servicioExternos.MultimediaDTO;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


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
    private Set<MultimediaDTO> contenidoMultimediaDTO = new HashSet<MultimediaDTO>();
    private String tipoDeOrigen;
    private Long idProxy;

}
