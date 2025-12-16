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
    private List<MultimediaOutputDTO> contenidoMultimedia;
    private Long idFuenteProxy;
    private String origen;
    private String autorVisible;
    private Long idContribuyente;


    public static HechoOutputDTO of(Hecho hecho){

        //revisado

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
                .categoria(hecho.getCategoria() != null ? hecho.getCategoria().getNombre() : null)
                .latitud(hecho.getCoordenada() != null ? hecho.getCoordenada().getLatitud() : null)
                .longitud(hecho.getCoordenada() != null ? hecho.getCoordenada().getLongitud() : null)
                .fechaAcontecimiento(hecho.getFechaAcontecimiento() != null ? hecho.getFechaAcontecimiento().toString() : null)
                .fechaReporte(hecho.getFechaReporte() != null ? hecho.getFechaReporte().toString() : null)
                .contenidoMultimedia(multimedia)
                .id(hecho.getId())
                .autorVisible(hecho.getContribuyente() != null ? hecho.getContribuyente().toString() : null)
                .idContribuyente(hecho.getContribuyente())
                .provincia(hecho.getProvincia() != null ? hecho.getProvincia().getNombre() : null)
                .municipio(hecho.getMunicipio() != null ? hecho.getMunicipio().getNombre() : null)
                .ciudad(hecho.getCiudad() != null ? hecho.getCiudad().getNombre() : null)
                .idFuenteProxy(idFuenteProxy)
                .origen(hecho.getTipoDeOrigen().toString())
                .build();
    }
}
