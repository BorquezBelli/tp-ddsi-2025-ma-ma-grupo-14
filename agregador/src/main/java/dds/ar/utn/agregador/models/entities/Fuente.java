package dds.ar.utn.agregador.models.entities;

import  dds.ar.utn.agregador.models.entities.hechos.Origen;
import lombok.Getter;

@Getter
public class Fuente {
    Origen origen;
    Long idEnServicio;

    public Fuente(Origen origen, Long id){
        this.origen = origen;
        this.idEnServicio = id;
    }
}
