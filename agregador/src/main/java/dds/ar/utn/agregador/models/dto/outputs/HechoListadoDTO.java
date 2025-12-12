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

    //revisado

    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private String provincia;
    private String municipio;
    private String ciudad;
    private String fechaAcontecimiento;
    private String fechaCarga;
    private String origen;
    private String idFuenteProxy;

    public static HechoListadoDTO of(Hecho hecho) {
        String idFuenteProxy = null;

        if (hecho.getFuente() != null
                && hecho.getFuente().getTipo() == TipoDeFuente.PROXY
                && hecho.getTipoDeOrigen() == TipoDeOrigen.METAMAPA) {

            idFuenteProxy = hecho.getFuente().getId() != null
                    ? hecho.getFuente().getId().toString()
                    : null;
        }

        return HechoListadoDTO.builder()
                .id(hecho.getId())
                .titulo(hecho.getTitulo())
                .descripcion(hecho.getDescripcion())
                .categoria(hecho.getCategoria() != null ? hecho.getCategoria().getNombre() : null)
                .provincia(hecho.getProvincia() != null ? hecho.getProvincia().getNombre() : null)
                .municipio(hecho.getMunicipio() != null ? hecho.getMunicipio().getNombre() : null)
                .ciudad(hecho.getCiudad() != null ? hecho.getCiudad().getNombre() : null)
                .fechaAcontecimiento(
                        hecho.getFechaAcontecimiento() != null ? hecho.getFechaAcontecimiento().toString() : null)
                .fechaCarga(
                        hecho.getFechaReporte() != null ? hecho.getFechaReporte().toString() : null)
                .origen(
                        hecho.getTipoDeOrigen() != null ? hecho.getTipoDeOrigen().toString() : null)
                .idFuenteProxy(idFuenteProxy)
                .build();
    }
}
