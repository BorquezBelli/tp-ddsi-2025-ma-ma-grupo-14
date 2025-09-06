package dds.ar.utn.RealizadorDeConsultas.Preguntas;


import dds.ar.utn.models.entities.Respuestas.Respuesta;

import java.util.List;

public interface IPregunta {
    public List<Respuesta> realizarPregunta();
}
