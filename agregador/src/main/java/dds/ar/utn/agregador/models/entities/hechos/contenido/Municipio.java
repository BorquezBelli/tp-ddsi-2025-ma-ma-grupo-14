package dds.ar.utn.agregador.models.entities.hechos.contenido;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class Municipio {
    private String clave;//este es el normalizado
    private String nombre; //este es el no normalizado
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
