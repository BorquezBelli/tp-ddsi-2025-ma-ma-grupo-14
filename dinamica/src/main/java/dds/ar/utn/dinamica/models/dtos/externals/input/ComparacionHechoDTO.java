package dds.ar.utn.dinamica.models.dtos.externals.input;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ComparacionHechoDTO {
        private String titulo;
        private String descripcion;
        private String categoria;
        private Double latitud;
        private Double longitud;
        private String fechaDeAcontecimiento;
}
