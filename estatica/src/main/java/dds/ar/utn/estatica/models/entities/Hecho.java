package dds.ar.utn.estatica.models.entities;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter @Setter
public class Hecho {
    private Long hechoId;
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Ubicacion ubicacion;
    private LocalDate fecha;
    private Boolean eliminado;
    private TipoContenidoMultimedia tipoContenidoMultimedia;
    private String path;

    public Hecho(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, LocalDate fecha) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fecha = fecha;
        this.eliminado = false;
    }

    public String getNombreDeCategoria(){
        return categoria.getNombre();
    }

    public double getLatitud(){return ubicacion.getLatitud();}
    public double getLongitud(){
        return ubicacion.getLongitud();
    }

    public void mostrarse(){
        System.out.printf("Titulo: %s - Descripcion: %s - Categoría: %s - Ubicacion: ( %f ; %f ) - Fecha: %s %n",this.getTitulo(),this.getDescripcion(),this.getNombreDeCategoria(),this.getLatitud(),this.getLongitud(),this.getFecha().toString());
    }
}
