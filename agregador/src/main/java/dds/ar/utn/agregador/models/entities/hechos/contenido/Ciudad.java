package dds.ar.utn.agregador.models.entities.hechos.contenido;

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
@Table(name = "ciudades")
public class Ciudad {
    @Id
    private String clave;
    @Column(name="nombre",nullable = false)
    private String nombre;
    public static Ciudad of(String nombre, String clave) {
        return Ciudad.builder()
                .nombre(nombre)
                .nombre(clave)
                .build();
    }
    public Boolean esLaMismaCiudadQue(String otraClave) {
        return this.clave.equals(otraClave);
    }
}
