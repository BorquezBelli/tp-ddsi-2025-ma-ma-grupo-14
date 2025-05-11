package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.fuente.FuenteEstatica;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.usuario.rol.Rol;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Builder
@AllArgsConstructor
@Getter
public class Coleccion {
    private String titulo;
    private String descripcion;
    @Setter private FuenteEstatica fuente;
    @Setter private CriterioDePertenencia criterioDePertenencia;

//La ventaja del metodo of es que puede incluir lógica adicional (si es necesario) antes de devolver la instancia,
// mientras que el constructor solo inicializa los valores. UTIL PARA EL CRITERIO DE PERTENENCIA
    public static Coleccion of(String titulo, String descripcion) {
        return Coleccion.builder()
                .titulo(titulo)
                .descripcion(descripcion)
                .build();
    }

    public Set<Hecho> obtenerHechos(ICondicion... condiciones){ //devuelve los hechos de la fuente que cumplen con el criterio de pertenencia
        if(condiciones == null || condiciones.length == 0){
           return fuente.getHechos().stream()
                   .filter(hecho -> !hecho.getEliminado())  // Filtro base para todos los casos
                   .filter(hecho -> criterioDePertenencia == null || // Aca agrego que si el criterio de pertenencia es nulo no se aplica filtro y si hay criterio se aplica que cumplan con el criterio
                           hecho.cumpleCriterio(this.criterioDePertenencia))
                   .collect(Collectors.toSet());
        }else{
            Set<Hecho> hechosAux=this.obtenerHechos();
            Set<Hecho> aux2 = hechosAux.stream().filter(hecho -> Arrays.stream(condiciones).allMatch(hecho::cumple)).collect(Collectors.toSet());
            return aux2;
        }
    }

    public void serNavegada(Rol rol, ICondicion... condiciones){
        this.obtenerHechos(condiciones).forEach(rol::navegarHecho);
    }
}
