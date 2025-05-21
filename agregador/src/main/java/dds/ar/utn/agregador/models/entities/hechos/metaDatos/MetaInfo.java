package dds.ar.utn.agregador.models.entities.hechos.metaDatos;

import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.Contribuyente;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;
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

    //private LocalDate fechaDeCreacion; YA NO ES NECESARIO, ANTES PENSABAMOS QUE IBAMOS A TENER QUE GESTIONAR EDICION, ESTO LO HACE DINAMICAS

    //private Contribuyente contribuyente; YA NO ES NECESARIO, ANTES PENSABAMOS QUE IBAMOS A TENER QUE GESTIONAR EDICION, ESTO LO HACE DINAMICAS

    //private Origen origen;//inmodificable
    //private String id; //inmodificable
    private IdHecho idHecho;

    public static MetaInfo of(IdHecho idHecho) {
        //return builder().origen(origen).id(id).etiquetas(new HashSet<>()).eliminado(false).build();
        return builder().idHecho(idHecho).etiquetas(new HashSet<>()).eliminado(false).build();
    }

    public void add(Etiqueta etiqueta) {
        etiquetas.add(etiqueta);
    }

    public void remove(Etiqueta etiqueta) {
        etiquetas.remove(etiqueta);
    }


}
