package dds.ar.utn.agregador.models.entities.colecciones;


import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.origenes.Origen;
import dds.ar.utn.agregador.models.entities.origenes.TipoDeOrigen;
import lombok.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Coleccion {

    private String titulo;
    private String descripcion;
    private List<Hecho> hechos;

    private String handle;

    private List<ICriterio> criteriosDePertenencia;

    private LocalDateTime fechaUltimaModificacionDeCriteriosDePertenencia;

    private LocalDateTime fechaUltimaModificacionDeOrigenes;

    private Set<Consenso> consensosNecesarios;

    private Set<Origen> origenesAsociados;

    public static Coleccion of(String handle, String titulo, String descripcion) {
        return Coleccion.builder()
                .handle(handle)
                .titulo(titulo)
                .descripcion(descripcion)
                .consensosNecesarios(new HashSet<>())
                .criteriosDePertenencia(new ArrayList<>())
                .origenesAsociados(new HashSet<>())
                .hechos(new ArrayList<>())
                .build();
    }

    public void agregarCriterios(ICriterio... criterios){
        criteriosDePertenencia.addAll(Arrays.asList(criterios));
    }

    public void quitarCriterio(ICriterio criterio){
        criteriosDePertenencia.remove(criterio);
    }


    public List<Hecho> obtenerHechos(ICriterio... criteriosFiltro){

        List<Hecho> hechosPersistidos = this.hechos;
        List<Hecho> hechosNoPersistidos = obtenerHechosDeOrigen(TipoDeOrigen.METAMAPA).stream().filter(hecho -> this.criteriosDePertenencia.stream().allMatch(hecho::cumple)).toList();

        List<Hecho> hechosTotales = Stream.concat(hechosPersistidos.stream(),hechosNoPersistidos.stream()).collect(Collectors.toList());

        //todo: nosotros tenemos una cantidad de filtros que pidio el usuario para navegar la coleccion
        //      no sabemos de qué tipo son, sabemos que las apis METAMAPA SOLO ACEPTAN UN PAR
        //      queremos que el filtrado lo haga la fuente METAMAPA, no pedir todos y que los filtros los aplique el agregador como hacemos ahora
        //      problema: debemos revisar cuales filtros que pidio el usuario se aceptan por parte de las fuentes metamapa
        //          el endpoint que acceden los visualizadores es el mismo que acceden otra instancia metamapa?
        //              o le limitamos los filtros al visualizador
        //              o le expandimos los filtros a las fuentes metamapa

        if(criteriosFiltro == null || criteriosFiltro.length == 0){
            //si no hay criterios extra se devuelve asi nomas
            return hechosTotales;
        }else{
            //si hay criterios extra, devolver los que cumplan con esta lista
            return hechosTotales.stream().filter(hecho-> Arrays.stream(criteriosFiltro).allMatch(hecho::cumple)).toList();
        }
    }

    public List<Hecho> obtenerHechosCurados(ICriterio... criterios){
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

    public void agregarOrigen(Origen origen){
        origenesAsociados.add(origen);
        this.setFechaUltimaModificacionDeOrigenes(LocalDateTime.now());
    }

    public void quitarOrigen(Origen origen){
        origenesAsociados.remove(origen);
        this.setFechaUltimaModificacionDeOrigenes(LocalDateTime.now());
    }

    public void vaciar(){
        hechos.clear();
    }

    public boolean cambioDeCriterioHaceMenosDeUnaHora(){
        Duration duration = Duration.between(this.getFechaUltimaModificacionDeCriteriosDePertenencia(), LocalDateTime.now());
        return duration.toHours() < 1 && duration.toMinutes() >= 0;
    }

    public boolean cambiaronOrigenesHaceMenosDeUnaHora(){
        Duration duration = Duration.between(this.getFechaUltimaModificacionDeOrigenes(), LocalDateTime.now());
        return duration.toHours() < 1 && duration.toMinutes() >= 0;
    }

    public void calcularHechos(List<Hecho> hechos){
        this.filtrarPorOrigenes(hechos).forEach(this::agregarHechoSiCumpleCriterios);
    }

    public List<Hecho> filtrarPorOrigenes(List<Hecho> hechos){
        return hechos.stream().filter(hecho-> origenesAsociados.contains(hecho.getOrigen())).toList();
    }




}
