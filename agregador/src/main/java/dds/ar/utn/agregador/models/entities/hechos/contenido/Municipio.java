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
    public static Municipio of(String nombre, String clave) {
        return Municipio.builder()
                .nombre(nombre)
                .nombre(clave)
                .build();
    }
    public Boolean esElMismoMunicipioQue(String otraClave) {
        return this.clave.equals(otraClave);
    }
}
