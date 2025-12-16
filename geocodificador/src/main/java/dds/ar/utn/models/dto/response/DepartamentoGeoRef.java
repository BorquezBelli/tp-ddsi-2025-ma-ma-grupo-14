package dds.ar.utn.models.dto.response;

import lombok.Data;

@Data
public class DepartamentoGeoRef {
    private String id;
    private String nombre;
    private Centroide centroide;
}
