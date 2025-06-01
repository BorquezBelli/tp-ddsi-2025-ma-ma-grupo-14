package dds.ar.utn.estatica.models.entities;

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
    public boolean esElMismoLugarQue(Ubicacion otraUbicacion){
        return Objects.equals(this.latitud, otraUbicacion.latitud) && Objects.equals(this.longitud, otraUbicacion.longitud);
    }

}
