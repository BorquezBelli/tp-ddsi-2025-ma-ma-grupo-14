package dds.ar.utn.proxy.models.entities;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Filtro {
    String categoria;
    String fecha_reporte_desde;
    String fecha_reporte_hasta;
    String fecha_acontecimiento_desde;
    String fecha_acontecimiento_hasta;
    String ubicacion;

    public static Filtro of(String categoria, String fecha_reporte_desde, String fecha_reporte_hasta, String fecha_acontecimiento_desde, String fecha_acontecimiento_hasta, String ubicacion){
        return builder()
                .categoria(categoria)
                .fecha_reporte_desde(fecha_reporte_desde)
                .fecha_reporte_hasta(fecha_reporte_hasta)
                .fecha_acontecimiento_desde(fecha_acontecimiento_desde)
                .fecha_acontecimiento_hasta(fecha_acontecimiento_hasta)
                .ubicacion(ubicacion)
                .build();
    }
}
