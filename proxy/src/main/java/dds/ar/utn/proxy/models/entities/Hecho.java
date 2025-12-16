package dds.ar.utn.proxy.models.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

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

    @Column(name = "origen")
    private String origen;

    @Column(name = "eliminado")
    private Boolean eliminado;

    @Column(name = "Enviado")
    private Boolean enviado;

    //Datos que me llegan de las fuentes
    @Column(name = "id_en_fuente", nullable = false, unique = true)
    private String idEnFuente;

    @Column(name = "titulo")
    private String titulo;

    @Lob
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "categoria", referencedColumnName = "nombre_normalizado")
    private Categoria categoria;

    @Column(name = "latitud")
    private Double latitud;

    @Column(name = "longitud")
    private Double longitud;

    @Column(name = "provincia")
    private String provincia;

    @Column(name = "municipio")
    private String municipio;

    @Column(name = "ciudad")
    private String ciudad;

    @Column(name = "fecha_acontecimiento")
    private LocalDateTime fechaAcontecimiento;

    @Column(name = "fecha_reporte")
    private LocalDateTime fechaReporte;

    @ElementCollection
    @CollectionTable(name = "hecho_multimedia", joinColumns = @JoinColumn(name = "hecho_idSistema"))
    private Set<ContenidoMultimedia> multimedia;

    @Column(name = "idProxy")
    private Long idProxy;



    public static Hecho of(
            String idEnFuente,
            String titulo,
            String descripcion,
            Categoria categoria,
            Double latitud,
            Double longitud,
            String provincia,
            String municipio,
            String ciudad,
            LocalDateTime fechaAcontecimiento,
            LocalDateTime fechaReporte,
            Set<ContenidoMultimedia> multimedia,
            String origen,
            Long idProxy
    ){
        return builder()
                .idEnFuente(idEnFuente)
                .titulo(titulo)
                .descripcion(descripcion)
                .categoria(categoria)
                .latitud(latitud)
                .longitud(longitud)
                .provincia(provincia)
                .municipio(municipio)
                .ciudad(ciudad)
                .fechaAcontecimiento(fechaAcontecimiento)
                .fechaReporte(fechaReporte)
                .multimedia(multimedia)
                .origen(origen)
                .idProxy(idProxy)
                .eliminado(false)
                .enviado(false)
                .build();
    }


    public boolean esIgual(Hecho hecho) {
        return titulo.equals(hecho.titulo)
                && descripcion.equals(hecho.descripcion)
                && categoria.equals(hecho.categoria)
                && latitud.equals(hecho.latitud)
                && longitud.equals(hecho.longitud)
                && fechaAcontecimiento.equals(hecho.fechaAcontecimiento);
    }

}
