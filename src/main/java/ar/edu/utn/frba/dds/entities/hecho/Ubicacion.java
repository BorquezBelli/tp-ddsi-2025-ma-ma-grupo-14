package ar.edu.utn.frba.dds.entities.hecho;

import lombok.Getter;

import java.util.Objects;

@Getter
public class Ubicacion {
    private Double latitud;
    private Double longitud;
    public Ubicacion(Double latitud, Double longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
    }
    public boolean esElMismoLugarQue(Ubicacion otraUbiacion){
        return Objects.equals(this.latitud, otraUbiacion.latitud) && Objects.equals(this.longitud, otraUbiacion.longitud);
    }

}
