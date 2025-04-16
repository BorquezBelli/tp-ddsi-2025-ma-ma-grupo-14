package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.fuente.Fuente;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Builder
@AllArgsConstructor
@Getter @Setter
public class Coleccion {
    private String titulo;
    private String descripcion;
    private Fuente fuente;
    private Criterio criterioDePertenencia;

//La ventaja del metodo of es que puede incluir lógica adicional (si es necesario) antes de devolver la instancia,
// mientras que el constructor solo inicializa los valores. UTIL PARA EL CRITERIO DE PERTENENCIA
    public static Coleccion of(String titulo, String descripcion, Fuente fuente, Criterio criterioDePertenencia) {
        return Coleccion.builder()
                .titulo(titulo)
                .descripcion(descripcion)
                .fuente(fuente)
                .criterioDePertenencia(criterioDePertenencia)
                .build();
    }

    public void cambiarCriterio(Criterio nuevoCriterio){ //los criterios los crean los administradores por afuera
        this.criterioDePertenencia = nuevoCriterio;
    }

    public List<Hecho> obtenerHechos(){ //devuelve los hechos de la fuente que cumplen con el criterio de pertenencia
        return fuente.obtenerHechos().stream().filter(hecho -> !hecho.getEliminado() && hecho.cumpleCriterio(this.criterioDePertenencia)).collect(Collectors.toList());
    }

    public List<Hecho> obtenerHechosFiltrados(ICaracteristica ... caracteristicas) {
        return this.obtenerHechos().stream().filter(hecho -> Arrays.stream(caracteristicas).allMatch(hecho::cumple)).collect(Collectors.toList());
    }
}
