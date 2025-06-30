package dds.ar.utn.estatica.models.entities;

import dds.ar.utn.estatica.models.entities.lector.ILector;
import dds.ar.utn.estatica.models.entities.lector.LectorCSV;
import lombok.Getter;
import lombok.Setter;

public class Fuente {
    @Getter @Setter
    private String nombre;
    @Getter @Setter
    private String archivo;
    @Getter @Setter
    private ILector lector;
}
