package dds.ar.utn.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="ciudades")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ciudad extends Persistente{

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "municipio_id",referencedColumnName = "id",  nullable = false)
    private Municipio municipio;
}
