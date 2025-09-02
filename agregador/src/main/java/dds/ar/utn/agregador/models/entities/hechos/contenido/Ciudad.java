package dds.ar.utn.agregador.models.entities.hechos.contenido;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class Ciudad {

    private String clave;//este es el normalizado
    private String nombre; //este es el no normalizado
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
