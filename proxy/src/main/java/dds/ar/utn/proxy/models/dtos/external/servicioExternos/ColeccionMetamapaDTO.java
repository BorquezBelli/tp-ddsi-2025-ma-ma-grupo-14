package dds.ar.utn.proxy.models.dtos.external.servicioExternos;

import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import lombok.Data;

import java.util.List;

@Data
public class ColeccionMetamapaDTO {
    private String titulo;
    private String descripcion;
    private String handle;
    private String idFuente;
    private List<HechoOutputDTO> hechoOutputDTOs;
}
