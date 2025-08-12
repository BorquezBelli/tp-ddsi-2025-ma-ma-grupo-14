package dds.ar.utn.agregador.models.dto.inputs;

import lombok.Data;

import java.util.List;

@Data
public class ColeccionInputDTO {
    private String titulo;
    private String descripcion;
    private List<String> consensosDeseados;
    //todo agregar origenes
}
