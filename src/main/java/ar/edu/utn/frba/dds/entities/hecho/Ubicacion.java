package ar.edu.utn.frba.dds.entities.hecho;

import lombok.Getter;

@Getter
public class Ubicacion { //no son strings las coordenas, son numeros
    private double latitud;
    private double longitud;
}
