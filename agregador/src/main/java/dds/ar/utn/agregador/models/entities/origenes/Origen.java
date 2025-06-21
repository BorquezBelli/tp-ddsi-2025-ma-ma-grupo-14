package dds.ar.utn.agregador.models.entities.origenes;

import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import lombok.Getter;

@Getter
public class Origen {
    private String nombre;
    private String id;
    private TipoDeOrigen tipo;
    private Fuente fuente;
}
