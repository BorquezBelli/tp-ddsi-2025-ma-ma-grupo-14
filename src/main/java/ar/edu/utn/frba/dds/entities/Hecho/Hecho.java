package ar.edu.utn.frba.dds.entities.Hecho;

public class Hecho {
    @Getter
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Ubicacion ubicacion;
    private List<Etiqueta> etiquetas;
    private ContenidoMultimedia contenidoMultimedia;
    private Date fechaAcontecimiento;
    private Origen origen;
    private Boolean eliminado;
}
