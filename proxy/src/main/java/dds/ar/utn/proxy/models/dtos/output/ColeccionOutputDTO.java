package dds.ar.utn.proxy.models.dtos.output;

import lombok.Data;

import java.util.List;

@Data
public class ColeccionOutputDTO {
    String titulo;
    String descripcion;
    String handle;
    List<HechoOutputDTO> hechos;
}
