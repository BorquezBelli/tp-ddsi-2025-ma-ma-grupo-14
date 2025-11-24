package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.TipoDeOrigen;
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
    private Long idFuenteProxy;

    public static HechoOutputDTO of(Hecho hecho){

        List<MultimediaOutputDTO> multimedia = null;
        Long idFuenteProxy = null;

        if(hecho.getMultimedia()!=null){
            multimedia = new ArrayList<>(hecho.getMultimedia().stream().map(MultimediaOutputDTO::of).toList());
        }

        if(hecho.getFuente().getTipo().equals(TipoDeFuente.PROXY) && hecho.getTipoDeOrigen().equals(TipoDeOrigen.METAMAPA)){
            idFuenteProxy = hecho.getFuente().getId();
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
                .idFuenteProxy(idFuenteProxy)
                .build();
    }
}
