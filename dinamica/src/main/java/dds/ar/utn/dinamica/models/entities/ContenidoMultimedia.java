package dds.ar.utn.dinamica.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "contenido_multimedia")
public class ContenidoMultimedia extends Persistente {
    @Column(name = "tipo", nullable = false)
    private String tipo;
    @Column(name = "path", nullable = false)
    private String path;
    @Column(name = "nombre", nullable = false)
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "hecho_id", nullable = false)
    private Hecho hecho;
}
