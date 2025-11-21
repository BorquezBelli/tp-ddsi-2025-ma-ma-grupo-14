package dds.ar.utn.models.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class GeoRefProvinciasResponse {
    private List<ProvinciaGeoRef> provincias;
}
