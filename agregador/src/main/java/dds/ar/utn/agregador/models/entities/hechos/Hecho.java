package dds.ar.utn.agregador.models.entities.hechos;

import dds.ar.utn.agregador.models.entities.colecciones.consensos.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import dds.ar.utn.agregador.models.entities.hechos.contenido.*;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import lombok.*;
import jakarta.persistence.*;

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
@Entity
@Table(name="hechos")
public class Hecho {

    @Id
    private String id;

    @Column(name = "titulo", nullable = false)
    private String titulo;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "fecha_acontecimiento", nullable = false)
    private LocalDateTime fechaAcontecimiento;

    @Column(name = "fecha_reporte", nullable = false)
    private LocalDateTime fechaReporte;

    @Column(name = "eliminado", nullable = false)
    private Boolean eliminado;

    @Column(name = "debe_recalcularse_en_todas_las_colecciones", nullable = false)
    private Boolean debeRecalcularseEnTodasLasColecciones;

    @Column(name = "debe_recalcularse_consensos", nullable = false)
    private Boolean debeRecalcularseConsensos;

    @Column(name = "contribuyente")
    private String contribuyente;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "categoria_clave", nullable = false)
    private Categoria categoria;

    @Embedded
    private Coordenada coordenada;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "provincia_clave", nullable = false)
    private Provincia provincia;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "municipio_clave", nullable = false)
    private Municipio municipio;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "ciudad_clave", nullable = false)
    private Ciudad ciudad;

    @ElementCollection
    @CollectionTable(name = "hecho_multimedia", joinColumns = @JoinColumn(name = "hecho_id"))
    private Set<ContenidoMultimedia> multimedia;

    @ElementCollection
    @CollectionTable(name = "hecho_etiquetas", joinColumns = @JoinColumn(name = "hecho_id"))
    private Set<Etiqueta> etiquetas;

    @Enumerated(EnumType.STRING)
    @ElementCollection
    @CollectionTable(name = "hecho_consenso", joinColumns = @JoinColumn(name = "hecho_id",referencedColumnName="id"))
    @Column(name = "consenso")
    private Set<Consenso> consensos;

    @Enumerated(EnumType.STRING)
    @Column(name="tipo_de_origen",nullable = false)
    private TipoDeOrigen tipoDeOrigen;

    @ManyToOne
    @JoinColumn(name = "fuente_id", nullable = false)
    private Fuente fuente;

    public static Hecho of(String titulo, String descripcion, Categoria categoria, Double latitud, Double longitud, LocalDateTime fechaAcontecimiento, Set<ContenidoMultimedia> multimedia, LocalDateTime fechaDeReporte, String contribuyente) {
        return builder()
                .titulo(titulo)
                .descripcion(descripcion)
                .categoria(categoria)
                .coordenada(Coordenada.of(latitud, longitud))
                .fechaAcontecimiento(fechaAcontecimiento)
                .fechaReporte(fechaDeReporte)
                .multimedia(multimedia)
                .etiquetas(new HashSet<>())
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