package dds.ar.utn.agregador.models.dto.inputs;

import dds.ar.utn.agregador.models.entities.hechos.*;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Ubicacion;
import lombok.Data;

import java.time.LocalDate;


@Data
public class HechoInputDTO {
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fecha;
    private String tipoContenidoMultimedia;
    private String path;
}
