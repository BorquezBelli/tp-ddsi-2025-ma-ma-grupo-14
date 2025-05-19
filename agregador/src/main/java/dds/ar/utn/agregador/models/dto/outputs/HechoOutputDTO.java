package dds.ar.utn.agregador.models.dto.outputs;

import lombok.AllArgsConstructor;


import java.time.LocalDate;


@AllArgsConstructor
public class HechoOutputDTO {

    private String titulo;
    private String descripcion;
    private String categoria; //es el string normalizado
    private String ubicacion;
    private String fecha;
    private String contenidoMultimedia;
}
