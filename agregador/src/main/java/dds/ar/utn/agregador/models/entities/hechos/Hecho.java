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

    @Id @Column(name ="id")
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

    @Column(name = "ultima_fecha_actualizacion", nullable = false)
    private LocalDateTime ultimaFechaActualizacion;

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
    @JoinColumn(name = "fuente_id", referencedColumnName = "id",nullable = false)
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
                .contribuyente(contribuyente)
        .build();
    }

    public void agregarEtiqueta(Etiqueta etiqueta) {
        etiquetas.add(etiqueta);
    }

    public void agregarConsenso(Consenso consenso){
        consensos.add(consenso);
    }

    public void vaciarConsensos(){
        consensos.clear();
    }


    public Boolean cumple(Criterio criterio) {
        Boolean respuesta = criterio.esCumplidoPor(this);
        return respuesta;
    }

    public Boolean cumpleConsensos(Set<Consenso> consensosNecesarios){

        if(consensosNecesarios == null || consensosNecesarios.isEmpty())
            return Boolean.TRUE;

        if(consensos == null || consensos.isEmpty())
            return Boolean.FALSE;

        return consensos.containsAll(consensosNecesarios);
    }

    public Boolean cumpleCriterios(List<Criterio> criterios) {
        Boolean respuesta = criterios.stream().allMatch(this::cumple);
        return respuesta;
    }

}