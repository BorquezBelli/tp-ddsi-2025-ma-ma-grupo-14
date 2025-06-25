package dds.ar.utn.agregador.schedulers;

import dds.ar.utn.agregador.services.IColeccionForSchedulerService;
import dds.ar.utn.agregador.services.IHechoServiceForConsensoScheduler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;

public class ConsensoScheduler {

    private final IHechoServiceForConsensoScheduler hechoServiceForConsensoScheduler;
    private static final Logger logger = LoggerFactory.getLogger(ConsensoScheduler.class);

    public ConsensoScheduler(IHechoServiceForConsensoScheduler hechoServiceForConsensoScheduler) {
        this.hechoServiceForConsensoScheduler = hechoServiceForConsensoScheduler;
    }

    @Scheduled(cron = "0 10 3 * * ?")
    public void  actualizarConsensos() {
        hechoServiceForConsensoScheduler.actualizarConsensos()
                .doOnSuccess(v -> logger.info("Consensos actualizados con éxito"))
                .doOnError(e -> logger.error("Error al actualizar consensos: {}", e.getMessage()))
                .subscribe();//esto NO es ni de respuesta asincronica ni trabaja asincronicamente
    }
}
