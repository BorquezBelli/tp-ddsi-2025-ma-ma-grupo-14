package ar.edu.utn.frba.dds.entities.fuente.estrategiasDeObtencionDeHechos;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;

import java.util.Set;

public interface EstrategiaDeObtencionDeHechos {
    public Set<Hecho> obtenerHechos();
}
