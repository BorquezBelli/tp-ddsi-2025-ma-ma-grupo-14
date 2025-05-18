package dds.ar.utn.agregador.models.dto.outputs;

import lombok.Data;


@Data
public class ColeccionOutputDTO {

    private String titulo;
    private String descripcion;

    public ColeccionOutputDTO(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

}
