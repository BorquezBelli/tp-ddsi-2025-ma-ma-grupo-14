package dds.ar.utn.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "provincias")
@Getter
@Setter
public class Provincia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "georef_id", unique = true, nullable = false)
    private String georefId;

    @Column(nullable = false)
    private String nombre;

    @Column(name = "lat")
    private Double lat;

    @Column(name = "lon")
    private Double lon;

    @OneToMany(mappedBy = "provincia", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Municipio> municipios = new ArrayList<>();

}
