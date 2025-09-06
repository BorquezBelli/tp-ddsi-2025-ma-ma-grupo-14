package dds.ar.utn.service.impl;


import dds.ar.utn.models.repositories.IRespuestaRepository;
import dds.ar.utn.models.entities.Respuestas.Respuesta;
import dds.ar.utn.models.entities.Respuestas.TipoPregunta;
import dds.ar.utn.service.IEstadisticasService;
import dds.ar.utn.utils.IEscritorCSV;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class estadisticasService implements IEstadisticasService {

    @Autowired
    private IRespuestaRepository respuestaRepository;

    @Autowired
    private IEscritorCSV escritorCSV;

    @Override
    public String buscarProvinciaConMasHechosDeColeccion(String id) {
        TipoPregunta pregunta = TipoPregunta.TOP_PROVINCIA_COLECCION;
        return respuestaRepository.findTopByTipoAndColeccionIdOrderByGeneradoEnDesc(pregunta, id)
                .map(Respuesta::getRespuestaPregunta).orElse("Sin datos para la coleccion "+ id);
    }

    @Override
    public String buscarCategoriaConMasHechos() {
        TipoPregunta pregunta = TipoPregunta.CATEGORIA_MAS_HECHOS;
        return respuestaRepository.findTopByTipoOrderByGeneradoEnDesc(pregunta)
                .map(Respuesta::getRespuestaPregunta).orElse("Sin datos calculados aun");
    }

    @Override
    public String buscarProvinciaConMasHechosDeCategoria(String categoriaId) {
        TipoPregunta pregunta = TipoPregunta.TOP_PROVINCIA_DE_CATEGORIA;
        return respuestaRepository.findTopByTipoAndCategoriaIdOrderByGeneradoEnDesc(pregunta,categoriaId)
                .map(Respuesta::getRespuestaPregunta).orElse("Sin datos para la categoria "+ categoriaId);
    }

    @Override
    public String buscarHoraConMasHechosDeCategoria(String categoriaId) {
        TipoPregunta pregunta = TipoPregunta.TOP_HORA_DE_CATEGORIA;
        return respuestaRepository.findTopByTipoAndCategoriaIdOrderByGeneradoEnDesc(pregunta,categoriaId)
                .map(Respuesta::getRespuestaPregunta).orElse("Sin datos para la categoria "+ categoriaId);
    }

    @Override
    public String buscarCantidadDeSolicitudesDeEliminacionSpam() {
        TipoPregunta pregunta = TipoPregunta.CANTIDAD_SOLICITUDES_SPAM;
        return respuestaRepository.findTopByTipoOrderByGeneradoEnDesc(pregunta)
                .map(Respuesta::getRespuestaPregunta).orElse("Sin datos calculados aun");
    }

    @Override
    public String generarArchivoCSV() {
        //obtener respuestas
        List<Respuesta> respuestas = respuestaRepository.findAll();
        //ordenar respuestas por tipo
        respuestas.sort(Comparator.comparing(respuesta -> {
            switch (respuesta.getTipoPregunta()) {
                case CANTIDAD_SOLICITUDES_SPAM:
                    return 1;
                case CATEGORIA_MAS_HECHOS:
                    return 2;
                case TOP_HORA_DE_CATEGORIA:
                    return 3;
                case TOP_PROVINCIA_DE_CATEGORIA:
                    return 4;
                case TOP_PROVINCIA_COLECCION:
                    return 5;
                default:
                    return 6;
            }
        }));
        //crear csv
        return escritorCSV.escribirArchivoCSV(respuestas);
    }

}
