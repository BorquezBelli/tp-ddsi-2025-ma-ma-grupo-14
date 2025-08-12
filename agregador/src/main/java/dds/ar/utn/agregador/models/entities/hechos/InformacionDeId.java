package dds.ar.utn.agregador.models.entities.hechos;

import dds.ar.utn.agregador.models.exceptions.IdDeHechoInvalido;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class InformacionDeId {
    Long idDeFuenteEnAgregador;
    Long idDeHechoEnFuente;

    public static InformacionDeId of(String id){
        if (id == null || !id.matches("\\d+-\\d+")) {
            throw new IdDeHechoInvalido("Id en formato invalido");
        }

        String[] parts = id.split("-");

        return builder().idDeFuenteEnAgregador(Long.parseLong(parts[0])).idDeHechoEnFuente(Long.parseLong(parts[1])).build();
    }

    public static String generarId(Long idDeFuenteEnAgregador, Long idDeHechoEnFuente){
        return idDeFuenteEnAgregador + "-" + idDeHechoEnFuente;
    }
}
