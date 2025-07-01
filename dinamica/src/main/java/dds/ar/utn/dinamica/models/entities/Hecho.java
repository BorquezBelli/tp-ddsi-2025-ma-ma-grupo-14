package dds.ar.utn.dinamica.models.entities;




import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class Hecho {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Ubicacion ubicacion;
    private LocalDateTime fechaAcontecimiento;
    private LocalDate fechaCreacion;
    private LocalDateTime fechaUltimoCambio;
    private ContenidoMultimedia contenidoMultimedia;
    private EstadoHecho estado;
    private Long idContribuyente;
    private Boolean eliminado;
    private Boolean modificado;

    private Contribuyente contribuyente;
}
