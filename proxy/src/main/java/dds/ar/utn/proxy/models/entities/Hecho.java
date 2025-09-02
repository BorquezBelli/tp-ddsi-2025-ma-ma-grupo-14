package dds.ar.utn.proxy.models.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "hechos")
public class Hecho {

    //Datos que me llegan de las fuentes
    private Long idEnFuente;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fechaAcontecimiento;
    private String fechaReporte;
    private String tipoContenidoMultimedia;
    private String path;
    //Metadata de los hechos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSistema; //ID que le asigno cuando entra a PROXY
    private String idDeLaFuente; //Nombre de la fuente de la que viene
    private String tipoDeFuente;
    private Boolean eliminado;
    private Boolean modificado;


    public static Hecho of(Long idEnFuente,
                           String titulo,
                           String descripcion,
                           String categoria,
                           Double latitud,
                           Double longitud,
                           String fechaAcontecimiento,
                           String fechaReporte,
                           String tipoContenidoMultimedia,
                           String path,
                           String idDeLaFuente,
                           String tipoDeFuente,
                           Boolean eliminado,
                           Boolean modificado) {
        return builder().
                idEnFuente(idEnFuente).
                titulo(titulo).
                descripcion(descripcion).
                categoria(categoria).
                latitud(latitud).
                longitud(longitud).
                fechaAcontecimiento(fechaAcontecimiento).
                fechaReporte(fechaReporte).
                tipoContenidoMultimedia(tipoContenidoMultimedia).
                path(path).
                idDeLaFuente(idDeLaFuente).
                tipoDeFuente(tipoDeFuente).
                eliminado(eliminado).
                modificado(modificado).
                build();
    }


    public boolean esIgual(Hecho hecho) {
        return titulo.equals(hecho.titulo)
                && descripcion.equals(hecho.descripcion)
                && categoria.equals(hecho.categoria)
                && latitud.equals(hecho.latitud)
                && longitud.equals(hecho.longitud)
                && fechaAcontecimiento.equals(hecho.fechaAcontecimiento);
    }

    public boolean fueActualizado(Hecho hecho){
        return !esIgual(hecho)
                || !fechaReporte.equals(hecho.fechaReporte)
                || !tipoContenidoMultimedia.equals(hecho.tipoContenidoMultimedia)
                || !path.equals(hecho.path);
    }
}
