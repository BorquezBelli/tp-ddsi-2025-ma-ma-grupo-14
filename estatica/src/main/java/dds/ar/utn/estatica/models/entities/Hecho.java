package dds.ar.utn.estatica.models.entities;
import lombok.*;

import java.time.LocalDate;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Hecho {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Ubicacion ubicacion;
    private LocalDate fecha;
    private Boolean eliminado;
    private Boolean nuevo;
    private TipoContenidoMultimedia tipoContenidoMultimedia;
    private String path;

    public double getLatitud(){return ubicacion.getLatitud();}
    public double getLongitud(){
        return ubicacion.getLongitud();
    }
}
