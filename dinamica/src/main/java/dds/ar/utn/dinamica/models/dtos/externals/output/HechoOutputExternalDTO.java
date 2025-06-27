package dds.ar.utn.dinamica.models.dtos.externals.output;

import lombok.Data;

@Data
public class HechoOutputExternalDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fecha;
    private String tipoContenidoMultimedia;
    private String path;
    private Character origen = 'e';
    private String fechaUltimoIngresoDeDatos; //ojo este puede traer conflico0s mas adelante
    private Boolean eliminado;
}
