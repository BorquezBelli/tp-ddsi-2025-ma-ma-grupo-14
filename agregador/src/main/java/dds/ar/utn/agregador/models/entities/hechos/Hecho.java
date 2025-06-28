package dds.ar.utn.agregador.models.entities.hechos;

import dds.ar.utn.agregador.models.entities.colecciones.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.origenes.Origen;
import dds.ar.utn.agregador.models.entities.origenes.TipoDeOrigen;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import lombok.*;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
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
    private LocalDate fechaAcontecimiento;
    private LocalDate fechaReporte;
    private ContenidoMultimedia contenidoMultimedia;
    private Set<Etiqueta> etiquetas;
    private boolean eliminado;
    private boolean modificadoEnAgregador;
    private List<Consenso> consensos;
    private Origen origen;

    public static Hecho of(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, LocalDate fechaAcontecimiento, ContenidoMultimedia contenidoMultimedia,LocalDate fechaDeReporte,Origen origen, List<Consenso> consensos) {
        return builder()
                .titulo(titulo)
                .descripcion(descripcion)
                .categoria(categoria)
                .ubicacion(ubicacion)
                .fechaAcontecimiento(fechaAcontecimiento)
                .fechaReporte(fechaDeReporte)
                .contenidoMultimedia(contenidoMultimedia)
                .etiquetas(new HashSet<>())
                .eliminado(false)
                .modificadoEnAgregador(true)
                .origen(origen)
                .consensos(consensos)
        .build();
    }

    public static Hecho of(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, LocalDate fecha, ContenidoMultimedia contenidoMultimedia,LocalDateTime fechaDeCreacion,Origen origen) {
        return builder()
                .titulo(titulo)
                .descripcion(descripcion)
                .categoria(categoria)
                .ubicacion(ubicacion)
                .fecha(fecha)
                .contenidoMultimedia(contenidoMultimedia)
                .etiquetas(new HashSet<>())
                .eliminado(false)
                .ultimaModificacion(fechaDeCreacion)
                .origen(origen)//todo debe llegar fecha de creacion de los modulos
                .consensos(new ArrayList<>())
                .build();
    }


    public void agregarEtiqueta(Etiqueta etiqueta) {
        if (this.getOrigen().getTipo() != TipoDeOrigen.CONTRIBUYENTE)
            throw new HechoInvalidoException( String.format("No se puede etiquetar el hecho %s porque es de tipo %s ", id ,this.getOrigen().getTipo().toString()));
        etiquetas.add(etiqueta);
        ultimaModificacion = LocalDateTime.now();
    }

    public void agregarConsenso(Consenso consenso){
        consensos.add(consenso);
    }

    public void vaciarConsensos(){
        consensos.clear();
    }


    public boolean cumple(ICriterio criterio) {
        return criterio.esCumplidoPor(this);
    }

    public boolean cumpleConsensos(Set<Consenso> consensosNecesarios){
        if(consensos == null || consensos.isEmpty())
            return false;
        return new HashSet<>(consensos).containsAll(consensosNecesarios);
    }

    public boolean recibioDatosHaceMenosDeUnaHora(){
        Duration duration = Duration.between(this.getUltimaModificacion(), LocalDateTime.now());
        return duration.toHours() < 1 && duration.toMinutes() >= 0;
    }

}

