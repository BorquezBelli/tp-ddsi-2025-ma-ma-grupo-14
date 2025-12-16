package dds.ar.utn.dinamica.models.dtos.externals.input;

import lombok.Data;

@Data
public class ConsensoDTO {
    String titulo;
    String descripcion;
    String categoria;
    Double latitud;
    Double longitud;
    String provincia;
    String municipio;
    String ciudad;
    String fechaAcontecimiento;

}
