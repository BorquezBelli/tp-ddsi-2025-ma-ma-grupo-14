package dds.ar.utn.proxy.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "colecciones")
public class Coleccion {
    @Id
    private String id;

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "idMetamapaOrigen")
    private String idMetamapa;

    @Column(name = "eliminada")
    private Boolean eliminada;

    public static Coleccion of(String titulo, String descripcion, String handle, String idMetamapa) {
        return builder().titulo(titulo).descripcion(descripcion).id(handle).idMetamapa(idMetamapa).eliminada(false).build();
    }
}
