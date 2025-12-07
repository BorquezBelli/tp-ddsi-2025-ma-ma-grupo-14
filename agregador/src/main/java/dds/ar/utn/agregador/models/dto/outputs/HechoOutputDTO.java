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

    private String id; //debe ser en formato "{inicial origen}+{id origen}"
    private String titulo;
    private String descripcion;
    private String categoria; //es el string normalizado
    private Double latitud;
    private Double longitud;
    private String provincia;
    private String municipio;
    private String ciudad;
    private String fechaAcontecimiento;
    private String fechaReporte;
    private List<MultimediaOutputDTO> multimedia;
    private Long idFuenteProxy;
    private String origen;
    private String autorVisible;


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
                .latitud(hecho.getCoordenada().getLatitud())
                .longitud(hecho.getCoordenada().getLongitud())
                .fechaAcontecimiento(hecho.getFechaAcontecimiento().toString())
                .fechaReporte(hecho.getFechaReporte().toString())
                .multimedia(multimedia)
                .id(hecho.getId())
                .autorVisible(hecho.getContribuyente())
                .provincia(hecho.getProvincia().getNombre())
                .municipio(hecho.getMunicipio().getNombre())
                .ciudad(hecho.getCiudad().getNombre())
                .idFuenteProxy(idFuenteProxy)
                .origen(hecho.getTipoDeOrigen().toString())
                .build();
    }
}
