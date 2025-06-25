package dds.ar.utn.proxy.models.entities;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Hecho {

    private String idDeLaFuente;
    private Long idEnFuente;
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
    private List<String> consensos;
    private Boolean modificado;
    //ordenar esto

    public void agregarConsenso(List<String> consensosAAgregar){consensos.addAll(consensosAAgregar);}

    public static Hecho of(String idDeLaFuente, Long idEnFuente, String titulo, String descripcion, String categoria, Double latitud, Double longitud, String fecha,String tipoContenidoMultimedia, String path, Boolean eliminado) {
        return builder().idDeLaFuente(idDeLaFuente).idEnFuente(idEnFuente).titulo(titulo).descripcion(descripcion).categoria(categoria).latitud(latitud).longitud(longitud).fecha(fecha).tipoContenidoMultimedia(tipoContenidoMultimedia).path(path).eliminado(eliminado).build();
    }


}
