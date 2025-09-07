package dds.ar.utn.agregador.models.dto.externals.outputs;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.format.DateTimeFormatter;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class HechoEstadisticasDTO {

    String id;
    String titulo;
    String provincia;
    String categoria;
    String fechaAcontecimiento;
    Boolean eliminado;


    public static HechoEstadisticasDTO of(Hecho hecho){
        return builder()
                .id(hecho.getId())
                .titulo(hecho.getTitulo())
                .provincia(hecho.getProvincia().getNombre())
                .categoria(hecho.getCategoria().getNombre())
                .fechaAcontecimiento(hecho.getFechaAcontecimiento().toString())
                .eliminado(hecho.getEliminado())
                .build();
    }
}
