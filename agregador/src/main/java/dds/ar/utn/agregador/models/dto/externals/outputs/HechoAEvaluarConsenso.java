package dds.ar.utn.agregador.models.dto.externals.outputs;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HechoAEvaluarConsenso {
    String titulo;
    String descripcion;
    String categoria;
    Double latitud;
    Double longitud;
    String fechaDeAcontecimiento;

    public static HechoAEvaluarConsenso of (Hecho hecho){
        return builder()
                .titulo(hecho.getTitulo())
                .descripcion(hecho.getDescripcion())
                .categoria(hecho.getCategoria().getNombre())
                .latitud(hecho.getUbicacion().getLatitud())
                .longitud(hecho.getUbicacion().getLongitud())
                .fechaDeAcontecimiento(hecho.getFechaAcontecimiento().toString())
                .build();
    }
}
