package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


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
    private List<MultimediaOutputDTO> contenidoMultimedia;
    private String provincia;
    private String municipio;
    private String ciudad;
    private String id; //debe ser en formato "{inicial origen}+{id origen}"
    private String contribuyente;

    public static HechoOutputDTO of(Hecho hecho){

        List<MultimediaOutputDTO> multimedia = null;

        if(hecho.getMultimedia()!=null){
            multimedia = new ArrayList<>(hecho.getMultimedia().stream().map(MultimediaOutputDTO::of).toList());
        }

        return HechoOutputDTO
                .builder()
                .titulo(hecho.getTitulo())
                .descripcion(hecho.getDescripcion())
                .categoria(hecho.getCategoria().getNombre())
                .ubicacion(String.format("(%s;%s)",hecho.getCoordenada().getLatitud().toString(),hecho.getCoordenada().getLongitud().toString()))
                .fecha(hecho.getFechaAcontecimiento().toString())
                .contenidoMultimedia(multimedia)
                .id(hecho.getId())
                .contribuyente(hecho.getContribuyente())
                .provincia(hecho.getProvincia().getNombre())
                .municipio(hecho.getMunicipio().getNombre())
                .ciudad(hecho.getCiudad().getNombre())
                .build();
    }
}
