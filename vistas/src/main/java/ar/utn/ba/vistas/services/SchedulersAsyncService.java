package ar.utn.ba.vistas.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicBoolean;

@Slf4j
@Service
public class SchedulersAsyncService {

    private final ServicioAgregador servicioAgregador;
    private final ServicioEstadistica servicioEstadistica;

    private final AtomicBoolean coleccionesRunning = new AtomicBoolean(false);
    private final AtomicBoolean consensosRunning   = new AtomicBoolean(false);
    private final AtomicBoolean hechosRunning      = new AtomicBoolean(false);
    private final AtomicBoolean preguntasRunning   = new AtomicBoolean(false);

    public SchedulersAsyncService(ServicioAgregador servicioAgregador,
                                  ServicioEstadistica servicioEstadistica) {
        this.servicioAgregador = servicioAgregador;
        this.servicioEstadistica = servicioEstadistica;
    }

    @Async("schedulersExecutor")
    public void actualizarColecciones() {
        if (!coleccionesRunning.compareAndSet(false, true)) {
            log.warn("Actualización de colecciones YA está en ejecución");
            return;
        }
        log.info("Inicio actualización de colecciones");
        try {
            servicioAgregador.forzarActualizacionColecciones();
            log.info("Fin actualización de colecciones");
        } catch (Exception e) {
            log.error("Error en actualización de colecciones", e);
        } finally {
            coleccionesRunning.set(false);
        }
    }

    @Async("schedulersExecutor")
    public void actualizarConsensos() {
        if (!consensosRunning.compareAndSet(false, true)) {
            log.warn("Actualización de consensos YA está en ejecución");
            return;
        }
        log.info("Inicio actualización de consensos");
        try {
            servicioAgregador.forzarActualizacionConsensos();
            log.info("Fin actualización de consensos");
        } catch (Exception e) {
            log.error("Error en actualización de consensos", e);
        } finally {
            consensosRunning.set(false);
        }
    }

    @Async("schedulersExecutor")
    public void actualizarHechos() {
        if (!hechosRunning.compareAndSet(false, true)) {
            log.warn("Actualización de hechos YA está en ejecución");
            return;
        }
        log.info("Inicio actualización de hechos");
        try {
            servicioAgregador.forzarActualizacionHechos();
            log.info("Fin actualización de hechos");
        } catch (Exception e) {
            log.error("Error en actualización de hechos", e);
        } finally {
            hechosRunning.set(false);
        }
    }

    @Async("schedulersExecutor")
    public void realizarPreguntas() {
        if (!preguntasRunning.compareAndSet(false, true)) {
            log.warn("Realizacion de preguntas YA está en ejecución");
            return;
        }
        log.info("Inicio realización de preguntas");
        try {
            servicioEstadistica.forzarRealizacionPreguntas();
            log.info("Fin realización de preguntas");
        } catch (Exception e) {
            log.error("Error en realización de preguntas", e);
        } finally {
            preguntasRunning.set(false);
        }
    }
}