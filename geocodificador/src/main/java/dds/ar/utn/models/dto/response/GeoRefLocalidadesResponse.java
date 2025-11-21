package dds.ar.utn.models.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class GeoRefLocalidadesResponse {
    private List<LocalidadGeoRef> localidades;
}
