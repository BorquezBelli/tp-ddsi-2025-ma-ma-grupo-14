package dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.impl;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.IModoDeNavegacion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import java.util.List;

public class Curada implements IModoDeNavegacion {


    @Override
    public List<Hecho> obtenerHechosAcordeAModo(Coleccion coleccion,List<ICriterio> criterios) {
        return coleccion.obtenerHechosCurados(criterios);
    }
}
