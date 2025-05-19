package dds.ar.utn.agregador.models.dto.outputs;

import lombok.Data;


@Data
public class ColeccionOutputDTO {

    private String titulo;
    private String descripcion;
    private String handle;

    public ColeccionOutputDTO(String titulo, String descripcion, String handle) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.handle = handle;
    }

}
