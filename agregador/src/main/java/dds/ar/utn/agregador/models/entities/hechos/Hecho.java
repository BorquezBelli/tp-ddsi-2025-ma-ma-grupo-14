package dds.ar.utn.agregador.models.entities.hechos;

import dds.ar.utn.agregador.models.entities.colecciones.CriterioDePertenencia;
import dds.ar.utn.agregador.models.entities.colecciones.ICondicion;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import lombok.*;

import java.time.LocalDate;
import java.util.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter @Setter
public class Hecho {

    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Ubicacion ubicacion;
    private LocalDate fecha;
    private String id;

    private Set<Etiqueta> etiquetas;
    private ContenidoMultimedia contenidoMultimedia;
    private Origen origen;
    private Boolean eliminado;

    public static Hecho of(String id, String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, LocalDate fecha) {
        return builder().id(id).titulo(titulo).descripcion(descripcion).categoria(categoria).ubicacion(ubicacion).fecha(fecha).eliminado(false).etiquetas(new HashSet<>()).build();
    }
    //metodos auxiliares
    public boolean cumple(ICondicion condicion) {
        return condicion.esCumplidaPor(this);
    }

    public void agregarEtiqueta(Etiqueta etiqueta) {
        etiquetas.add(etiqueta);
    }

}

