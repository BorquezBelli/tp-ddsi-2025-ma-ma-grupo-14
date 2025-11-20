package dds.ar.utn.agregador.models.entities.hechos.contenido;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter

@Entity
@Table(name = "provincias")
public class Provincia {
    @Id @Column(name="clave")
    private String clave;
    @Column(name="nombre",nullable = false)
    private String nombre;
    public static Provincia of(String nombre, String clave) {
        return Provincia.builder()
                .nombre(nombre)
                .nombre(clave)
                .build();
    }
    public Boolean esLaMismaProvinciaQue(String otraClave) {
        return this.clave.equals(otraClave);
    }
}