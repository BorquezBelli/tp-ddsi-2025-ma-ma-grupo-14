package dds.ar.utn.agregador.models.entities.hechos.contenido;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class Provincia {
    private String clave;//este es el normalizado
    private String nombre; //este es el no normalizado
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