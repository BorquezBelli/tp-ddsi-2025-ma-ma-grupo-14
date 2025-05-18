package dds.ar.utn.agregador.models.entities.hechos.metaDatos;

import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.Contribuyente;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class MetaInfo{

    private Set<Etiqueta> etiquetas;
    @Setter
    private Boolean eliminado;

    @Setter
    private LocalDate fechaDeCreacion; //no necesario para creacion, el service es el encargado de modifica (el repositorio de hechos no lo toca)
    @Setter
    private Contribuyente contribuyente; //no necesario para creacion, el service es el encargado de modifica (el repositorio de hechos no lo toca)

    private Origen origen;//inmodificable
    private String id; //inmodificable


    public static MetaInfo of(Origen origen, String id) {
        return builder().origen(origen).id(id).etiquetas(new HashSet<>()).eliminado(false).build();
    }

    public void add(Etiqueta etiqueta) {
        etiquetas.add(etiqueta);
    }

    public void remove(Etiqueta etiqueta) {
        etiquetas.remove(etiqueta);
    }


}
