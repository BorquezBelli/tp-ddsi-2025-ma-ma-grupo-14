package dds.ar.utn.estatica.models.entities;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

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

    @Column(name = "fechaAcontecimiento", nullable = false)
    private LocalDate fechaAcontecimiento;

    @Column(name = "fechaReporte", nullable = false)
    private LocalDateTime fechaReporte;

    @Column(name = "eliminado", columnDefinition = "BOOLEAN")
    private Boolean eliminado;

    @Column(name = "nuevo", columnDefinition = "BOOLEAN")
    private Boolean nuevo;

    public double getLatitud(){return ubicacion.getLatitud();}
    public double getLongitud(){
        return ubicacion.getLongitud();
    }
}
