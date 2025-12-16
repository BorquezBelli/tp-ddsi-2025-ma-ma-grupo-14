package dds.ar.utn.agregador.models.dto.externals.outputs;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class HechoAEvaluarConsenso {

    //revisado

    String titulo;
    String descripcion;
    String categoria;
    Double latitud;
    Double longitud;
    String provincia;
    String municipio;
    String ciudad;
    String fechaAcontecimiento;

    public static HechoAEvaluarConsenso of(Hecho hecho) {
        return HechoAEvaluarConsenso.builder()
                .titulo(hecho.getTitulo())
                .descripcion(hecho.getDescripcion())
                .categoria(
                        hecho.getCategoria() != null ? hecho.getCategoria().getNombre() : null
                )
                .latitud(
                        hecho.getCoordenada() != null ? hecho.getCoordenada().getLatitud() : null
                )
                .longitud(
                        hecho.getCoordenada() != null ? hecho.getCoordenada().getLongitud() : null
                )
                .provincia(
                        hecho.getProvincia() != null ? hecho.getProvincia().getNombre() : null
                )
                .municipio(
                        hecho.getMunicipio() != null ? hecho.getMunicipio().getNombre() : null
                )
                .ciudad(
                        hecho.getCiudad() != null ? hecho.getCiudad().getNombre() : null
                )
                .fechaAcontecimiento(
                        hecho.getFechaAcontecimiento() != null ? hecho.getFechaAcontecimiento().toString() : null
                )
                .build();
    }


    // fundamental que los pibes NORMALICEN lo que se les manda, porque mandamos los nombres, no las claves
    // estatica --> ya esta
    // dinamica --> ya esta
    // proxy -->
}
