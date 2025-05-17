package dds.ar.utn.proxy.models.entities;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Hecho {

    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private LocalDateTime fecha;
    private Boolean eliminado;

    public static Hecho of(Long id, String titulo, String descripcion, String categoria, Double latitud, Double longitud, LocalDateTime fecha, Boolean eliminado) {
        return builder().id(id).titulo(titulo).descripcion(descripcion).categoria(categoria).latitud(latitud).longitud(longitud).fecha(fecha).eliminado(eliminado).build();
    }


}
