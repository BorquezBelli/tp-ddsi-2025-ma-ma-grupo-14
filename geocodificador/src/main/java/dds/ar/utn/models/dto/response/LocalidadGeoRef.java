package dds.ar.utn.models.dto.response;

import lombok.Data;

@Data
public class LocalidadGeoRef {
    private String id;
    private String nombre;
    private Centroide centroide;
}
