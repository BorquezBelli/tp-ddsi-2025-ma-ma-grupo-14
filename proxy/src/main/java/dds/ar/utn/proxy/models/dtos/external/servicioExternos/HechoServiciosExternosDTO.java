package dds.ar.utn.proxy.models.dtos.external.servicioExternos;

import lombok.Data;

@Data
public class HechoServiciosExternosDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fecha_hecho;
    private String created_at;
    private String tipoContenidoMultimedia;
    private String path;
    private String tipoFuente;
    private Long id_proxy;

}

//Como METAMAPA y API devuelven cosas muy parecidas, la unica diferencia es que METAMAPA puede entregar un tipo de contenido multimedia y el path y la api NO
//uso el mismo DTO para los dos. Si no se lee la clave que quiero en el JSON se rellena como NULL asi que no hay problema porq nunca lo voy a usar
//Para esta entrega no vale la pena separar estos DTOs