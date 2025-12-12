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

    //revisado

    String id;
    String titulo;
    String provincia;
    String categoria;
    String fechaAcontecimiento;
    Boolean eliminado;


    public static HechoEstadisticasDTO of(Hecho hecho) {
        return HechoEstadisticasDTO.builder()
                .id(hecho.getId())
                .titulo(hecho.getTitulo())
                .provincia(
                        hecho.getProvincia() != null ? hecho.getProvincia().getNombre() : null
                )
                .categoria(
                        hecho.getCategoria() != null ? hecho.getCategoria().getNombre() : null
                )
                .fechaAcontecimiento(
                        hecho.getFechaAcontecimiento() != null ? hecho.getFechaAcontecimiento().toString() : null
                )
                .eliminado(hecho.getEliminado())
                .build();
    }

}
