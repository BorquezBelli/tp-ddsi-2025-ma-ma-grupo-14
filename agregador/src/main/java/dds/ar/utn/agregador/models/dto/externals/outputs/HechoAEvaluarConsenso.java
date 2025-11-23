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
    String fechaDeAcontecimiento;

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
                .fechaDeAcontecimiento(hecho.getFechaAcontecimiento().toString())
                .build();
    }

    //todo fundamental que los pibes NORMALIZEN lo que se les manda
}
