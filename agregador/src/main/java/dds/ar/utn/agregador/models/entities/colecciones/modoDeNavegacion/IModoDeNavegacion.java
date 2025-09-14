package dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.utils.INormalizador;

import java.util.List;

public interface IModoDeNavegacion {

    List<Hecho> obtenerHechosAcordeAModo(Coleccion coleccion, List<Criterio> criterios, INormalizador normalizador);
    String getQueryParamValue();
}
