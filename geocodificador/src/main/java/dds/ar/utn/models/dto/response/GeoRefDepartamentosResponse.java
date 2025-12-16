package dds.ar.utn.models.dto.response;

import lombok.Data;

import java.util.List;
@Data
public class GeoRefDepartamentosResponse {
    private List<DepartamentoGeoRef> departamentos;

}
