package dds.ar.utn.estatica.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;
@Getter
@AllArgsConstructor
@Embeddable
@NoArgsConstructor
public class Ubicacion {
    @Column(name = "latitud")
    private Double latitud;

    @Column(name = "longitud")
    private Double longitud;

  //  public Ubicacion(Double latitud, Double longitud) {
    //    this.latitud = latitud;
      //  this.longitud = longitud;
    //}
    public boolean esElMismoLugarQue(Ubicacion otraUbicacion){
        return Objects.equals(this.latitud, otraUbicacion.latitud) && Objects.equals(this.longitud, otraUbicacion.longitud);
    }

}
