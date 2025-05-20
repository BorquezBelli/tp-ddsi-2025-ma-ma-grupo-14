package dds.ar.utn.proxy.models.dtos.external.servicioExternos;

import lombok.Data;

import java.util.List;

@Data
public class ColeccionResponseMetamapaDTO {
    private List<ColeccionMetamapaDTO> coleccionesDTO;
}
