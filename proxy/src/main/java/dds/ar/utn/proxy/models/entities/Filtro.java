package dds.ar.utn.proxy.models.entities;

import lombok.*;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Filtro {
    private String categoria;
    private String ciudad;
    private String municipio;
    private String provincia;
    private String fechaAcontecimientoDesde;
    private String fechaAcontecimientoHasta;
    private String fechaReporteDesde;
    private String fechaReporteHasta;
    private String tipoDeOrigen;

    public static Filtro of(
            String categoria,
            String ciudad,
            String municipio,
            String provincia,
            String fechaAcontecimientoDesde,
            String fechaAcontecimientoHasta,
            String fechaReporteDesde,
            String fechaReporteHasta,
            String tipoDeOrigen
    ){
        return builder()
                .categoria(categoria)
                .ciudad(ciudad)
                .municipio(municipio)
                .provincia(provincia)
                .fechaAcontecimientoDesde(fechaAcontecimientoDesde)
                .fechaAcontecimientoHasta(fechaAcontecimientoHasta)
                .fechaReporteDesde(fechaReporteDesde)
                .fechaReporteHasta(fechaReporteHasta)
                .tipoDeOrigen(tipoDeOrigen)
                .build();
    }
}
