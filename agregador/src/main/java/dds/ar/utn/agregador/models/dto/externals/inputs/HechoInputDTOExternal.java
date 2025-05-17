package dds.ar.utn.agregador.models.dto.externals.inputs;

import dds.ar.utn.agregador.models.entities.hechos.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.Set;

@Data
public class HechoInputDTOExternal {
        private String titulo;
        private String descripcion;
        private String categoria;
        private Double latitud;
        private Double longitud;
        private String fecha;
        private Long id;
        private String tipoContenidoMultimedia;
        private String path;
        private String origen;
}
