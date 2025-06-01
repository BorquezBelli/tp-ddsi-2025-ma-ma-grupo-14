package dds.ar.utn.agregador.models.entities.hechos.datos.contenido;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class Ubicacion {
    private Double latitud;
    private Double longitud;

    public static Ubicacion of(Double latitud, Double longitud) {
        return builder().latitud(latitud).longitud(longitud).build();
    }

    public boolean esElMismoLugarQue(Ubicacion otraUbicacion){
        return Objects.equals(this.latitud, otraUbicacion.latitud) && Objects.equals(this.longitud, otraUbicacion.longitud);
    }

}
