package dds.ar.utn.estatica.models.entities;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "hechos")
public class Hecho {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "descripcion", columnDefinition = "TEXT",  nullable = false)
    private String descripcion;

    @Column(name = "categoria")
    private String categoria;

    @Embedded
    private Ubicacion ubicacion;

    @Column(name = "fecha")
    private LocalDate fecha;

    private Boolean eliminado;
    private Boolean nuevo;

    @Enumerated(EnumType.STRING)
    private TipoContenidoMultimedia tipoContenidoMultimedia;

    private String path;

    public double getLatitud(){return ubicacion.getLatitud();}
    public double getLongitud(){
        return ubicacion.getLongitud();
    }
}
