package dds.ar.utn.models.dtos.input;

import lombok.Data;

import java.util.List;

@Data
public class ColeccionInputDTO {
    String id;
    String titulo;
    List<HechoInputDTO> hechos;
    Boolean eliminada;
}
