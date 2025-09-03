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
    //Metadata de los hechos
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String idSistema; //ID que le asigno cuando entra a PROXY

    //Estos valores todavia no los guardo, tengo que hablar con los de agregador para ver bien que quieren hacer
    private String idDeLaFuente; //Nombre de la fuente de la que viene
    private String tipoDeFuente;

    @Column(name = "eliminado", nullable = false)
    private Boolean eliminado;

    @Column(name = "modificado", nullable = false)
    private Boolean modificado;

    //Datos que me llegan de las fuentes
    @Column(name = "id_en_origen")
    private Long idEnFuente;

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "descripcion")
    private String descripcion;


    private String categoria;

    @Column(name = "latitud")
    private Double latitud;

    @Column(name = "longitud")
    private Double longitud;

    @Column(name = "fecha_acontecimiento")
    private String fechaAcontecimiento;

    @Column(name = "fecha_reporte")
    private String fechaReporte;

    @Column(name = "tipo_contenido_multimedia")
    private String tipoContenidoMultimedia;

    @Column(name = "path_contenido_multimedia")
    private String path;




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
