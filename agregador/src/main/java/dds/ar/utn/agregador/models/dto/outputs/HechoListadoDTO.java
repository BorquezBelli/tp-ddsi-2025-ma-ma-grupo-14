package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.TipoDeOrigen;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HechoListadoDTO {
    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private String provincia;
    private String municipio;
    private String ciudad;
    private String fecha_acontecimiento;
    private String fecha_carga;
    private String origen;
    private String idFuenteProxy;

    public static HechoListadoDTO of(Hecho hecho){
        String idFuenteProxy=null;
        if(hecho.getFuente().getTipo().equals(TipoDeFuente.PROXY) && hecho.getTipoDeOrigen().equals(TipoDeOrigen.METAMAPA)){
            idFuenteProxy = hecho.getFuente().getId().toString();
        }
        return HechoListadoDTO
                .builder()
                .id(hecho.getId())
                .titulo(hecho.getTitulo())
                .descripcion(hecho.getDescripcion())
                .categoria(hecho.getCategoria().getNombre())
                .provincia(hecho.getProvincia().getNombre())
                .municipio(hecho.getMunicipio().getNombre())
                .ciudad(hecho.getCiudad().getNombre())
                .fecha_acontecimiento(hecho.getFechaAcontecimiento().toString())
                .fecha_carga(hecho.getFechaReporte().toString())
                .origen(hecho.getTipoDeOrigen().toString())
                .idFuenteProxy(idFuenteProxy)
                .build();
    }
}
