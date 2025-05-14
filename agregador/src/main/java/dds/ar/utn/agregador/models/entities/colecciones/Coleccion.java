package dds.ar.utn.agregador.models.entities.colecciones;

import dds.ar.utn.agregador.models.entities.Fuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.*;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class Coleccion {
    private String titulo;
    private String descripcion;
    private List<Hecho> hechos;
    private List<Fuente> fuentes;
    private CriterioDePertenencia criterioDePertenencia; //usar solo en refresco

//La ventaja del metodo of es que puede incluir lógica adicional (si es necesario) antes de devolver la instancia,
// mientras que el constructor solo inicializa los valores. UTIL PARA EL CRITERIO DE PERTENENCIA
    public static Coleccion of(String titulo, String descripcion) {
        return Coleccion.builder()
                .titulo(titulo)
                .descripcion(descripcion)
                .build();
    }

    public List<Hecho> obtenerHechos(ICondicion... condiciones){ //devuelve los hechos que cumplen con las condiciones / se supone que YA cumplen el criterio de pertenencia
        if(condiciones == null || condiciones.length == 0){
           return hechos;
        }else{//obtener solo los hechos que cumplan todas las condiciones
            return hechos.stream().filter(hecho-> Arrays.stream(condiciones).allMatch(hecho::cumple)).collect(Collectors.toList());
        }
    }

}
