package dds.ar.utn.models.entities;

import jakarta.persistence.*;
import lombok.*;

@MappedSuperclass
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public abstract class Persistente {

    @Id @Column(name = "id")
    private String id;

    @Column(nullable = false)
    private String nombre;

    @Column(name = "lat")
    private Float lat;

    @Column(name = "lon")
    private Float lon;


}
