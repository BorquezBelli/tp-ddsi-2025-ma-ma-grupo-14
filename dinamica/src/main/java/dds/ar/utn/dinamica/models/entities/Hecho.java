package dds.ar.utn.dinamica.models.entities;


/*
* Fecha de creacion
* if usuario null
*   NO SCHEDULER
* */

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class Hecho {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Ubicacion ubicacion;
    private String fecha;
    private LocalDate fechaCreacion;
    private LocalDate fechaUltimoCambio;
    private ContenidoMultimedia contenidoMultimedia;
    private EstadoHecho estado;
    private Long idContribuyente;
    private Boolean eliminado;
    private Boolean modificado;

    private Contribuyente contribuyente;
}
