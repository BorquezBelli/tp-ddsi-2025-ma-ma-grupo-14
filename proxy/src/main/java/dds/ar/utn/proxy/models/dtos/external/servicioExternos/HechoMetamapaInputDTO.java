package dds.ar.utn.proxy.models.dtos.external.servicioExternos;

import lombok.Data;

import java.util.List;

@Data
public class HechoMetamapaInputDTO {

    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fechaAcontecimiento;
    private String fechaReporte;
    private List<MultimediaDTO> contenidoMultimedia;
    private String origen;
    private String contribuyente;
    private String provincia;
    private String municipio;
    private String ciudad;
    private Long idProxy;


}
