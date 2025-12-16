package dds.ar.utn.agregador.models.entities.hechos.contenido;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter

@Entity
@Table(name = "municipios")
public class Municipio {
    @Id @Column(name="clave")
    private String clave;
    @Column(name="nombre",nullable = false)
    private String nombre;
    public static Municipio of(String clave, String nombre) {
        return Municipio.builder()
                .nombre(nombre)
                .clave(clave)
                .build();
    }
}
