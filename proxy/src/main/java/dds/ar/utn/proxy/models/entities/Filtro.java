package dds.ar.utn.proxy.models.entities;

import lombok.*;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Filtro {
    private String titulo;
    private String descripcion;
    private String categoria;
    private String latitud;
    private String longitud;
    private Set<String> etiquetas;
    private String ciudad;
    private String municipio;
    private String provincia;
    private String fechaAcontecimientoDesde;
    private String fechaAcontecimientoHasta;
    private String fechaReporteDesde;
    private String fechaReporteHasta;
    private String tipoDeOrigen;

    public static Filtro of(
            String titulo,
            String descripcion,
            String categoria,
            String latitud,
            String longitud,
            Set<String> etiquetas,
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
                .titulo(titulo)
                .descripcion(descripcion)
                .categoria(categoria)
                .latitud(latitud)
                .longitud(longitud)
                .etiquetas(etiquetas)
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
