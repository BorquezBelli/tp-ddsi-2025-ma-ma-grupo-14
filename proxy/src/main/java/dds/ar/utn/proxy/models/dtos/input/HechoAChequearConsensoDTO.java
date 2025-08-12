package dds.ar.utn.proxy.models.dtos.input;

import lombok.Data;

@Data
public class HechoAChequearConsensoDTO {
    String titulo;
    String descripcion;
    String categoria;
    Double latitud;
    Double longitud;
    String fechaAcontecimiento;
}
