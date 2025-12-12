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
    String titulo;
    String descripcion;
    String categoria;
    Double latitud;
    Double longitud;
    String provincia;
    String municipio;
    String ciudad;
    String fechaAcontecimiento;

    public static HechoAEvaluarConsenso of (Hecho hecho){
        return builder()
                .titulo(hecho.getTitulo())
                .descripcion(hecho.getDescripcion())
                .categoria(hecho.getCategoria().getNombre())
                .latitud(hecho.getCoordenada().getLatitud())
                .longitud(hecho.getCoordenada().getLongitud())
                .provincia(hecho.getProvincia().getNombre())
                .municipio(hecho.getMunicipio().getNombre())
                .ciudad(hecho.getCiudad().getNombre())
                .fechaAcontecimiento(hecho.getFechaAcontecimiento().toString())
                .build();
    }

    // fundamental que los pibes NORMALICEN lo que se les manda, porque mandamos los nombres, no las claves
    // estatica --> ya esta
    // dinamica --> ya esta
    // proxy -->
}
