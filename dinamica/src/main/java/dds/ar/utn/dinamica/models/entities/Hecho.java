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
    private LocalDate fechaCreacion;
    private LocalDate fechaUltimoCambio;
    private String descripcion;

    private Contribuyente contribuyente;
    private ContenidoMultimedia contenidoMultimedia;
}
