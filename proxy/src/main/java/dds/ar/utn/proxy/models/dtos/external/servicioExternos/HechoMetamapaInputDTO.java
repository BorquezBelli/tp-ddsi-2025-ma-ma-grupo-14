package dds.ar.utn.proxy.models.dtos.external.servicioExternos;

import lombok.Data;

import java.util.List;

@Data
public class HechoMetamapaInputDTO {
    private String titulo;
    private String descripcion;
    private String categoria;
    private String ubicacion;
    private String fecha;
    private List<String> contenidoMultimedia;
    private String provincia;
    private String municipio;
    private String ciudad;
    private String id;
    private String contribuyente;


}
