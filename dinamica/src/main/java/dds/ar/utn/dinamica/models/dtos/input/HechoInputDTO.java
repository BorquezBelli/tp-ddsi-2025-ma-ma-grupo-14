package dds.ar.utn.dinamica.models.dtos.input;

import dds.ar.utn.dinamica.models.dtos.MultimediaDTO;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
public class HechoInputDTO {
    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private List<MultimediaDTO> multimedia;
    private Long idContribuyente; //si es null, es anonimo
    private Boolean eliminado;
    private LocalDateTime fechaAcontecimiento;//debería creo que sea un string
    private String provincia;
    private String municipio;
    private String ciudad;
}
