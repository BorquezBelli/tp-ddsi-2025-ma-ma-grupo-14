package dds.ar.utn.agregador.models.entities.hechos;

import dds.ar.utn.agregador.models.entities.colecciones.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.contenido.*;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import lombok.*;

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
    private Coordenada coordenada;
    private Provincia provincia;
    private Municipio municipio;
    private Ciudad ciudad;
    private LocalDate fechaAcontecimiento;
    private LocalDateTime fechaReporte;
    private ContenidoMultimedia contenidoMultimedia;
    private List<Etiqueta> etiquetas;
    private Boolean eliminado;
    private Boolean modificadoEnAgregador;
    private List<Consenso> consensos;

    private String contribuyente;

    public static Hecho of(String titulo, String descripcion, Categoria categoria, Double latitud, Double longitud, LocalDate fechaAcontecimiento, ContenidoMultimedia contenidoMultimedia, LocalDateTime fechaDeReporte, String contribuyente) {
        return builder()
                .titulo(titulo)
                .descripcion(descripcion)
                .categoria(categoria)
                .coordenada(Coordenada.of(latitud, longitud))
                .fechaAcontecimiento(fechaAcontecimiento)
                .fechaReporte(fechaDeReporte)
                .contenidoMultimedia(contenidoMultimedia)
                .etiquetas(new ArrayList<>())
                .eliminado(false)
                .modificadoEnAgregador(true)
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

