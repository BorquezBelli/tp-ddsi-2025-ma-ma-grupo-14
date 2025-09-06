package dds.ar.utn.utils;

import dds.ar.utn.models.entities.Respuestas.Respuesta;

import java.util.List;

public interface IEscritorCSV {
    public String escribirArchivoCSV(List<Respuesta> respuestas);
}
