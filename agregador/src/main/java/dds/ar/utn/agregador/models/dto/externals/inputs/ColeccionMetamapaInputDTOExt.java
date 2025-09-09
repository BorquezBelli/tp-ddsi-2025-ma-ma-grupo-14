package dds.ar.utn.agregador.models.dto.externals.inputs;


import lombok.Data;

import java.util.List;

@Data
public class ColeccionMetamapaInputDTOExt {
    private String id;
    private String titulo;
    private String descripcion;

    private List<HechoInputDTOExternal> hechos;


}
