package dds.ar.utn.schedulers;


import dds.ar.utn.RealizadorDeConsultas.Preguntas.IPregunta;
import dds.ar.utn.models.entities.Repositories.IRespuestaRepository;
import dds.ar.utn.models.entities.Respuestas.Respuesta;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class preguntasScheduler {
    private final List<IPregunta> preguntas;
    private final IRespuestaRepository respuestaRepository;

    public preguntasScheduler(List<IPregunta> preguntas, IRespuestaRepository respuestaRepository) {
        this.preguntas = preguntas;
        this.respuestaRepository = respuestaRepository;
    }

    @Scheduled(cron = "0 0 * * * *") // Creo que como se actualiza el repo en agregador cada una hora esta bueno refrescar tambien las stats cada 1 hora
    public void realizarPregunta() {
        List<Respuesta>  respuestas = new ArrayList<>();

        for (IPregunta pregunta : preguntas) {
            respuestas.addAll(pregunta.realizarPregunta());
        }

        respuestaRepository.saveAll(respuestas);
    }
}
