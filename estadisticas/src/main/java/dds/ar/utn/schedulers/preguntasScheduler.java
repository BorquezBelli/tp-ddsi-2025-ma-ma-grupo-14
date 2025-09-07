package dds.ar.utn.schedulers;


import dds.ar.utn.service.IRepositorioService;
import dds.ar.utn.utils.imp.Preguntas.IPregunta;
import dds.ar.utn.models.repositories.IRespuestaRepository;
import dds.ar.utn.models.entities.Respuestas.Respuesta;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class preguntasScheduler {
    private final List<IPregunta> preguntas;
    private final IRespuestaRepository respuestaRepository;
    private final IRepositorioService  repositorioService;

    public preguntasScheduler(List<IPregunta> preguntas, IRespuestaRepository respuestaRepository, IRepositorioService repositorioService) {
        this.preguntas = preguntas;
        this.respuestaRepository = respuestaRepository;
        this.repositorioService = repositorioService;
    }

    @Scheduled(cron = "0 0 * * * *") // Creo que como se actualiza el repo en agregador cada una hora esta bueno refrescar tambien las stats cada 1 hora
    public void realizarPregunta() {
        repositorioService.actualizarRepositorios();

        List<Respuesta>  respuestas = new ArrayList<>();
        for (IPregunta pregunta : preguntas) {
            respuestas.addAll(pregunta.realizarPregunta());
        }

        respuestaRepository.saveAll(respuestas);
    }
}
