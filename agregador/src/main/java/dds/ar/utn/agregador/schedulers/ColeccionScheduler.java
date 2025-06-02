package dds.ar.utn.agregador.schedulers;

import dds.ar.utn.agregador.services.IColeccionForSchedulerService;
import dds.ar.utn.agregador.services.IColeccionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import reactor.core.publisher.Mono;

public class ColeccionScheduler {

    private final IColeccionForSchedulerService coleccionForSchedulerService;
    private static final Logger logger = LoggerFactory.getLogger(ColeccionScheduler.class);

    public ColeccionScheduler(IColeccionForSchedulerService coleccionForSchedulerService) {
        this.coleccionForSchedulerService = coleccionForSchedulerService;
    }

    @Scheduled(fixedRate = 3600000)//debe ser cada una hora
    public void  actualizarColecciones() {
        coleccionForSchedulerService.actualizarColecciones()
                .doOnSuccess(v -> logger.info("Colecciones actualizadas con exito"))
                .doOnError(e -> logger.error("Error al actualizar colecciones {}", e.getMessage()))
                .subscribe();//esto NO es ni de respuesta asincronica ni trabaja asincronicamente
    }
}
