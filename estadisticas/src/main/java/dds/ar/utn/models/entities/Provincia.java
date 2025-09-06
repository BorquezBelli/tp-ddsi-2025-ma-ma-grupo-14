package dds.ar.utn.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter

@Entity
@Table(name = "provincias")
public class Provincia {
    @Id
    private String clave;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    public static Provincia of(String nombre, String clave) {
        return Provincia.builder()
                .nombre(nombre)
                .nombre(clave)
                .build();
    }

}