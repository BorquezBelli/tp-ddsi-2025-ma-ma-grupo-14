package dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.impl;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.IModoDeNavegacion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.utils.INormalizador;

import java.util.List;

public class Curada implements IModoDeNavegacion {


    @Override
    public List<Hecho> obtenerHechosAcordeAModo(Coleccion coleccion, List<Criterio> criterios, INormalizador normalizador) {
        return coleccion.obtenerHechosCurados(criterios,normalizador);
    }

    @Override
    public String getQueryParamValue() {
        return "CURADA";
    }
}
