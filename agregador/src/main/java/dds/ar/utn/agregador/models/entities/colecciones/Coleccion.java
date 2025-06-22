package dds.ar.utn.agregador.models.entities.colecciones;


import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.origenes.Origen;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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

    private List<Consenso> consensosNecesarios;

    private List<Origen> origenesAsociados;

    public static Coleccion of(String handle, String titulo, String descripcion, List<Consenso> consensos) {
        return Coleccion.builder()
                .handle(handle)
                .titulo(titulo)
                .descripcion(descripcion)
                .consensosNecesarios(consensos)
                .criteriosDePertenencia(new ArrayList<>())
                .origenesAsociados(new ArrayList<>())
                .build();
    }

    public void agregarCriterios(ICriterio... criterios){
        criteriosDePertenencia.addAll(Arrays.asList(criterios));
    }

    public void quitarCriterio(ICriterio criterio){
        criteriosDePertenencia.remove(criterio);
    }


    public List<Hecho> obtenerHechos(ICriterio... criterios){ //devuelve los hechos que cumplen con las condiciones / se supone que YA cumplen el criterio de pertenencia
        if(criterios == null || criterios.length == 0){
            //todo pedir a todos los origenes de tipo METAMAPPA que pasen solo los hechos de ese origen
            //estos hechos pedidos se complementan con los de la coleccion
           return hechos;
        }else{//obtener solo los hechos que cumplan todas las condiciones
            //todo pedir a todos los origenes de tipo METAMAPPA que pasen solo los hechos de ese origen
            //estos hechos pedidos se complementan con los de la coleccion
            return hechos.stream().filter(hecho-> Arrays.stream(criterios).allMatch(hecho::cumple)).collect(Collectors.toList());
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

    public void agregarHechoSiCumpleCriterios(Hecho hecho){
        if(criteriosDePertenencia != null){
            if(criteriosDePertenencia.stream().allMatch(hecho::cumple))
                hechos.add(hecho);
        }else{
            hechos.add(hecho);
        }
    }

    public void quitarHechosEliminados(){
        //todo
    }

    public void vaciar(){
        //todo -> realmente se usa?
    }
}
