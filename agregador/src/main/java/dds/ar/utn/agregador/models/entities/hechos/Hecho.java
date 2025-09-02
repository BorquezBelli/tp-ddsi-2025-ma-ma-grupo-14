package dds.ar.utn.agregador.models.entities.hechos;

import dds.ar.utn.agregador.models.entities.colecciones.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.origenes.Origen;
import dds.ar.utn.agregador.models.entities.origenes.TipoDeOrigen;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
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
    private LocalDateTime fechaReporte;
    private ContenidoMultimedia contenidoMultimedia;
    private Set<Etiqueta> etiquetas;
    private Boolean eliminado;
    private Boolean modificadoEnAgregador;
    private List<Consenso> consensos;
    private Origen origen;
    private String contribuyente;

    public static Hecho of(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, LocalDate fechaAcontecimiento, ContenidoMultimedia contenidoMultimedia,LocalDateTime fechaDeReporte,Origen origen, List<Consenso> consensos,String contribuyente) {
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
                .contribuyente(contribuyente)
        .build();
    }

    public void agregarEtiqueta(Etiqueta etiqueta) {
        if (this.getOrigen().getTipo() != TipoDeOrigen.CONTRIBUYENTE)
            throw new HechoInvalidoException( String.format("No se puede etiquetar el hecho %s porque es de tipo %s ", id ,this.getOrigen().getTipo().toString()));
        etiquetas.add(etiqueta);
        modificadoEnAgregador = true;
    }

    public void agregarConsenso(Consenso consenso){
        consensos.add(consenso);
    }

    public void vaciarConsensos(){
        consensos.clear();
    }


    public boolean cumple(Criterio criterio) {
        return criterio.esCumplidoPor(this);
    }

    public boolean cumpleConsensos(Set<Consenso> consensosNecesarios){
        if(consensos == null || consensos.isEmpty())
            return false;
        return new HashSet<>(consensos).containsAll(consensosNecesarios);
    }

    public boolean modificadoEnAgregador(){
        if(modificadoEnAgregador){
            modificadoEnAgregador = false;
            return true;
        }else{
            return false;
        }
    }

    public TipoDeOrigen getTipoDeOrigen() {
       return null;//todo
    }

}

