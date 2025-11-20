package dds.ar.utn.agregador.models.entities.hechos.contenido;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter

@Embeddable
public class Coordenada {

    @Column
    private Double latitud;
    @Column
    private Double longitud;

    public static Coordenada of(Double latitud, Double longitud) {
        return builder().latitud(latitud).longitud(longitud).build();
    }

    public boolean esElMismoLugarQue(Coordenada otraCoordenada){
        return Objects.equals(this.latitud, otraCoordenada.latitud) && Objects.equals(this.longitud, otraCoordenada.longitud);
    }

}
