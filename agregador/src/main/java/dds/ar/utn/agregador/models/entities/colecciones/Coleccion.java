package dds.ar.utn.agregador.models.entities.colecciones;


import dds.ar.utn.agregador.models.entities.colecciones.consensos.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.TipoDeOrigen;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "colecciones")
public class Coleccion {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name="titulo")
    private String titulo;

    @Column(name="descripcion")
    private String descripcion;

    @Column(name ="eliminada")
    private Boolean eliminada;
    //MANY TO MANY UNIDIRECCIONAL
    @ManyToMany
    @JoinTable(
            name="coleccion_hecho",
            joinColumns = @JoinColumn(name = "coleccion_id",referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "hecho_id",referencedColumnName = "id")
    )
    private Set<Hecho> hechos;

    //ONE TO MANY UNI-DIRECCIONAL
    @OneToMany
    @JoinColumn(name = "coleccion_id",referencedColumnName = "id")
    private List<Criterio> criteriosDePertenencia;

    //MANY TO MANY UNIDIRECCIONAL
    @ManyToMany
    @JoinTable(
            name="coleccion_fuente",
            joinColumns = @JoinColumn(name = "coleccion_id",referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "fuente_id",referencedColumnName = "id")
    )
    private Set<Fuente> fuentes;

    @Transient  //esto es para que no se persista este atributo
    private Fuente fuenteProxyDeOrigen;

    //ONE TO MANY UNIDIRECCIONAL
    @Enumerated(EnumType.STRING)
    @ElementCollection()
    @CollectionTable(name = "coleccion_consenso",
            joinColumns = @JoinColumn(name = "coleccion_id",referencedColumnName="id")
    )
    @Column(name = "consenso")
    private Set<Consenso> consensosNecesarios;

    @Column(name="ultima_fecha_actualizacion")
    private LocalDateTime ultimaFechaActualizacion;

    @Column(name="ultima_fecha_cambio_de_contenido")
    private LocalDateTime ultimaFechaCambioDeContenido;

    public static Coleccion of( String titulo, String descripcion) {
        return Coleccion.builder()
                .titulo(titulo)
                .descripcion(descripcion)
                .criteriosDePertenencia(new ArrayList<>())
                .fuentes(new HashSet<>())
                .hechos(new HashSet<>())
                .consensosNecesarios(new HashSet<>())
                .build();
    }

    public void agregarCriterios(List<Criterio> criterios){
        criteriosDePertenencia.addAll(criterios);
    }

    public void quitarCriterio(Criterio criterio){
        criteriosDePertenencia.remove(criterio);
    }


    public List<Hecho> obtenerHechos(List<Criterio> criteriosFiltro){

        Set<Hecho> hechosPersistidos = this.hechos;
        List<Hecho> hechosNoPersistidos = obtenerHechosDeOrigen(TipoDeOrigen.METAMAPA).stream().filter(hecho -> this.criteriosDePertenencia.stream().allMatch(hecho::cumple)).toList();
        //todo lo que hacemos es obtener los hechos de metamapa y despues los filtramos, NO, hay que mandarle los filtros, que el los filtra y nosotros simplemente recibirlos.

        List<Hecho> hechosTotales = Stream.concat(hechosPersistidos.stream(),hechosNoPersistidos.stream()).collect(Collectors.toList());

        //TODO IMPORTANTE
        //primero obtener los hechos de la coleccion
        //si la coleccion tiene fuentes proxy asociadas, pedir hechos

        //si la coleccion es interna, puede tener fuentes proxy asociadas
        //si la coleccion es externa, no tendra fuentes


        if(criteriosFiltro == null || criteriosFiltro.isEmpty()){
            //si no hay criterios extra se devuelve asi nomas
            return hechosTotales;
        }else{
            //si hay criterios extra, devolver los que cumplan con esta lista
            return hechosTotales.stream().filter(hecho-> criteriosFiltro.stream().allMatch(hecho::cumple)).toList();
        }
    }

    public List<Hecho> obtenerHechosCurados(List<Criterio> criterios){
        List<Hecho> hechos = this.obtenerHechos(criterios);//este ya devuelve todos los hechos que tengan que ser
        if(consensosNecesarios == null || consensosNecesarios.isEmpty()){
            return hechos;
        }else{
            return hechos.stream().filter(hecho -> hecho.cumpleConsensos(consensosNecesarios)).collect(Collectors.toList());
        }

    }

    public List<Hecho> obtenerHechosDeOrigen(TipoDeOrigen tipoDeOrigen){
        Set<Origen> origenesFiltrados = this.origenesAsociados.stream().filter(origen -> origen.esDe(tipoDeOrigen)).collect(Collectors.toSet());
        return origenesFiltrados.stream().flatMap(origen -> origen.obtenerHechos().stream()).collect(Collectors.toList());
    }

    public void agregarHechoSiCumpleCriterios(Hecho hecho){
        if(criteriosDePertenencia != null){
            if(criteriosDePertenencia.stream().allMatch(hecho::cumple))
                this.agregarHechoOReemplazarSiYaEstaba(hecho);
        }else{
            this.agregarHechoOReemplazarSiYaEstaba(hecho);
        }
    }

    public void agregarHechoOReemplazarSiYaEstaba(Hecho hecho){
        Hecho hechoViejo = hechos.stream().filter(h -> h.getId().equals(hecho.getId())).findFirst().orElse(null);
        if(hechoViejo != null)
            hechos.remove(hechoViejo);
        hechos.add(hecho);
    }

    public void agregarConsenso(Consenso consenso){
        consensosNecesarios.add(consenso);
    }

    public void quitarConsenso(Consenso consenso){
        consensosNecesarios.remove(consenso);
    }

    public void agregarFuente(Fuente fuente){
        fuentes.add(fuente);
        this.setOrigenesModificados(true);
    }

    public void quitarFuente(Fuente fuente){
        fuentes.remove(fuente);
        this.setOrigenesModificados(true);
    }

    public void vaciar(){
        hechos.clear();
    }

    public void calcularHechos(Set<Hecho> hechos){
        this.filtrarPorOrigenes(hechos).forEach(this::agregarHechoSiCumpleCriterios);
    }

    public Set<Hecho> filtrarPorFuentes(List<Hecho> hechos){
        return null;
    }

    public void marcarEliminada(){
        eliminada=true;
    }

    public void vaciarCriterios(){
        return;
    }

    public void quitarHechos(Set<Hecho> hechosAQuitar){
        hechos.removeAll(hechosAQuitar);
    }

}
