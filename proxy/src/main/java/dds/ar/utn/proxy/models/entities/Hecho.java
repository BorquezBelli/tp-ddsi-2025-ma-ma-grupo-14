package dds.ar.utn.proxy.models.entities;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Hecho {

    private String idFuente;
    private Long idSistema;
    private String nombreFuente;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fecha;
    private String tipoContenidoMultimedia;
    private String path;
    private Boolean eliminado;

    public static Hecho of(String id, String titulo, String descripcion, String categoria, Double latitud, Double longitud, String fecha,String tipoContenidoMultimedia, String path, Boolean eliminado) {
        return builder().idFuente(id).titulo(titulo).descripcion(descripcion).categoria(categoria).latitud(latitud).longitud(longitud).fecha(fecha).tipoContenidoMultimedia(tipoContenidoMultimedia).path(path).eliminado(eliminado).build();
    }


}
