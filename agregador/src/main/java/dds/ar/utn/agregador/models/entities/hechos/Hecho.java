package dds.ar.utn.agregador.models.entities.hechos;

import dds.ar.utn.agregador.models.entities.colecciones.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.ICriterio;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.origenes.Origen;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Hecho {

    private String id;

    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Ubicacion ubicacion;
    private LocalDate fecha;
    private ContenidoMultimedia contenidoMultimedia;
    private Set<Etiqueta> etiquetas;
    private Boolean eliminado;
    private LocalDateTime ultimoIngresoDeDatos;
    private List<Consenso> consensos;

    private Origen origen;

    public static Hecho of(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, LocalDate fecha, ContenidoMultimedia contenidoMultimedia,LocalDateTime fechaDeCreacion,Origen origen, List<Consenso> consensos) {
        return builder()
                .titulo(titulo)
                .descripcion(descripcion)
                .categoria(categoria)
                .ubicacion(ubicacion)
                .fecha(fecha)
                .contenidoMultimedia(contenidoMultimedia)
                .etiquetas(new HashSet<>())
                .eliminado(false)
                .ultimoIngresoDeDatos(fechaDeCreacion)
                .origen(origen)//todo debe llegar fecha de creacion de los modulos
                .consensos(consensos)
        .build();
    }


    public boolean cumple(ICriterio criterio) {
        return criterio.esCumplidoPor(this);
    }

    public boolean cumpleConsensos(List<Consenso> consensosNecesarios){
        if(consensos == null || consensos.isEmpty())
            return false;
        return new HashSet<>(consensos).containsAll(consensosNecesarios);
    }

}

