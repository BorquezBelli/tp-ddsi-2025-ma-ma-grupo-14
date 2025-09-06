package dds.ar.utn.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder

@Setter
@Getter

@Entity
@Table(name="solicitudes")
public class SolicitudDeEliminacion {
    @Id
    private Long id;

    @Column(name = "es_spam")
    private Boolean esSpam;

    public static SolicitudDeEliminacion of(Long id, Boolean esSpam) {
        return SolicitudDeEliminacion.builder().id(id).esSpam(esSpam).build();
    }

}