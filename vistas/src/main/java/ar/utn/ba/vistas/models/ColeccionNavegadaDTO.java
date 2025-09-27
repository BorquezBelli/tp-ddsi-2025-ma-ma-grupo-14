package ar.utn.ba.vistas.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ColeccionNavegadaDTO {

    private PaginaDeHechos pagina;
    private String titulo;
}
