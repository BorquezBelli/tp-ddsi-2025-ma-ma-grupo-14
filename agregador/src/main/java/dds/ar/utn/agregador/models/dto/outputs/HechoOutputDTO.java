package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class HechoOutputDTO {

    private String titulo;
    private String descripcion;
    private String categoria; //es el string normalizado
    private String ubicacion;
    private String fecha;
    private String contenidoMultimedia;
    private String idAlfanumerico; //debe ser en formato "{inicial origen}+{id origen}"

    public static HechoOutputDTO of(Hecho hecho){
        return HechoOutputDTO
                .builder()
                .titulo(hecho.getTitulo())
                .descripcion(hecho.getDescripcion())
                .categoria(hecho.getCategoria().getNombre())
                .ubicacion(String.format("(%s;%s)",hecho.getUbicacion().getLatitud().toString(),hecho.getUbicacion().getLongitud().toString()))
                .fecha(hecho.getFecha().toString())
                .contenidoMultimedia(hecho.getContenidoMultimedia().getPath())
                .idAlfanumerico(hecho.getIdAlfanumerico())
                .build();
    }
}
