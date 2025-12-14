package dds.ar.utn.agregador.models.entities.colecciones;


import dds.ar.utn.agregador.models.entities.colecciones.consensos.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import dds.ar.utn.agregador.utils.INormalizador;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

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

    @ManyToMany(fetch= FetchType.LAZY)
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
    private LocalDateTime ultimaFechaActualizacion; //se usa

    @Column(name="ultima_fecha_cambio_de_contenido")
    private LocalDateTime ultimaFechaCambioDeContenido;

    public static Coleccion of(String titulo, String descripcion) {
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


    public List<Hecho> obtenerHechosSinCurar(List<Criterio> criteriosFiltro, INormalizador normalizador){

        Set<Hecho> hechos = new HashSet<>(this.hechos.stream().filter(hecho -> hecho.cumpleCriterios(criteriosFiltro)).toList());
        //primero obtener los hechos de la coleccion
        Set<Fuente> fuentesProxy = this.fuentes.stream().filter(f-> f.getTipo() == TipoDeFuente.PROXY).collect(Collectors.toSet());

        //si la coleccion es interna, puede tener fuentes proxy asociadas
        //si la coleccion es externa, no tendra fuentes
        if(!fuentesProxy.isEmpty()){

            Set<Criterio> criterios = new HashSet<>();

            if(criteriosFiltro != null)
                criterios.addAll(criteriosFiltro);

            if(this.criteriosDePertenencia != null)
                criterios.addAll(this.criteriosDePertenencia);

            if(criterios.stream().noneMatch(criterio -> criterio.getQueryParamName().equals("tipo_de_origen") && !criterio.getQueryParamValue().equals("METAMAPA"))){

                fuentesProxy.forEach(f->{
                    // debemos, por cada fuente proxy
                    // debemos pasar los criterios de la coleccion como query params
                    // debemos pasar los criterios filtro como query params
                    // debemos agregar consensos como query params
                    hechos.addAll(f.pedirHechosMetamapa(normalizador, null,criterios));

                    //si la coleccion tiene fuentes proxy asociadas, pedir hechos
                });

            }

        }

        return hechos.stream().toList();

    }

    public List<Hecho> obtenerHechosCurados(List<Criterio> criteriosFiltro, INormalizador normalizador){

        Set<Hecho> hechos = new HashSet<>(this.hechos.stream().filter(hecho -> hecho.cumpleConsensos(this.consensosNecesarios) && hecho.cumpleCriterios(criteriosFiltro)).toList());
        //primero obtener los hechos de la coleccion
        Set<Fuente> fuentesProxy = this.fuentes.stream().filter(f-> f.getTipo() == TipoDeFuente.PROXY).collect(Collectors.toSet());

        //si la coleccion es interna, puede tener fuentes proxy asociadas
        //si la coleccion es externa, no tendra fuentes

        if(!fuentesProxy.isEmpty()){

            Set<Criterio> criterios = new HashSet<>();

            if(criteriosFiltro != null)
                criterios.addAll(criteriosFiltro);

            if(this.criteriosDePertenencia != null)
                criterios.addAll(this.criteriosDePertenencia);

            if(criterios.stream().noneMatch(criterio -> criterio.getQueryParamName().equals("tipo_de_origen") && !criterio.getQueryParamValue().equals("METAMAPA"))){

                fuentesProxy.forEach(f->{
                    // debemos, por cada fuente proxy
                    // debemos pasar los criterios de la coleccion como query params
                    // debemos pasar los criterios filtro como query params
                    // debemos agregar consensos como query params
                    hechos.addAll(f.pedirHechosMetamapa(normalizador, this.consensosNecesarios,criterios));

                    //si la coleccion tiene fuentes proxy asociadas, pedir hechos
                });

            }

        }

        return hechos.stream().toList();

    }


    public void agregarHechoSiCumpleCriterios(Hecho hecho){
        if(criteriosDePertenencia != null){
            if(hecho.cumpleCriterios(this.criteriosDePertenencia))
                hechos.add(hecho);
        }else{
                hechos.add(hecho);
        }
    }


    public void agregarConsenso(Consenso consenso){
        consensosNecesarios.add(consenso);
    }

    public void vaciarConsensos(){
        this.consensosNecesarios.clear();
    }

    public Boolean asociadoAFuente(Fuente fuente){
        return this.fuentes.contains(fuente);
    }

    public void agregarFuente(Fuente fuente){
        fuentes.add(fuente);
    }

    public void vaciarFuentes(){
        this.fuentes.clear();
    }

    public void quitarEliminados(){
        this.hechos.removeIf(hecho -> hecho.getEliminado().equals(Boolean.TRUE));
    }


    public void vaciar(){
        hechos.clear();
    }

    public void calcularHechos(Set<Hecho> hechos){
        Set <Hecho> hechosDeFuentes = this.filtrarPorFuentes(hechos);
        hechosDeFuentes.forEach(this::agregarHechoSiCumpleCriterios);
    }

    public void marcarEliminada(){
        this.setEliminada(true);
    }

    public void vaciarCriterios(){
        this.criteriosDePertenencia.clear();
    }

    public void quitarHechos(Set<Hecho> hechosAQuitar){
        hechos.removeAll(hechosAQuitar);
    }

    private Set<Hecho> filtrarPorFuentes(Set<Hecho> hechos){
        if(this.fuentes == null || this.fuentes.isEmpty()){
            return hechos;
        }else{
            return hechos.stream().filter(hecho -> this.fuentes.contains(hecho.getFuente())).collect(Collectors.toSet());
        }
    }


    public <T extends Criterio> T findCriterio( Class<T> tipo) {
        if (this.criteriosDePertenencia == null || this.criteriosDePertenencia.isEmpty()) return null;
        return this.criteriosDePertenencia.stream()
                .filter(tipo::isInstance)
                .map(tipo::cast)
                .findFirst()
                .orElse(null);
    }

    //este último metodo busca un criterio de una clase determinada en una coleccion



}
