package ar.edu.utn.frba.dds.entities.hecho;

import lombok.Getter;

@Getter
public class Ubicacion { //no son strings las coordenas, son numeros
    private String latitud;
    private String longitud;
    public Ubicacion(String latitud, String longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
    }
}
