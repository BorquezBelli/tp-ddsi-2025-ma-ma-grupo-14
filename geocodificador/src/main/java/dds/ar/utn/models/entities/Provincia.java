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
public class Provincia extends Persistente{
    @OneToMany(mappedBy = "provincia", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Municipio> municipios = new ArrayList<>();

}
