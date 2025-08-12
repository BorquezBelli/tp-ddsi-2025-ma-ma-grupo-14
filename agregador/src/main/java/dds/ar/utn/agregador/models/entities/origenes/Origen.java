package dds.ar.utn.agregador.models.entities.origenes;

import dds.ar.utn.agregador.models.dto.externals.inputs.HechoInputDTOExternal;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class Origen {
    private String nombre;
    private String id;
    private TipoDeOrigen tipo;
    private Fuente fuente;

    public boolean esDe(TipoDeOrigen tipoDeOrigen){
        return this.tipo == tipoDeOrigen;
    }

    public static Origen of(String nombre, String id, TipoDeOrigen tipo, Fuente fuente) {
        return builder().nombre(nombre).id(id).tipo(tipo).fuente(fuente).build();
    }

    public List<Hecho> obtenerHechos(){
        return this.fuente.obtenerHechosDeUnOrigen(this);
    }
}
