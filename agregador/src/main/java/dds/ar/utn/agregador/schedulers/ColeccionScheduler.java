package dds.ar.utn.agregador.schedulers;

import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForColeccionScheduler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ColeccionScheduler {

    private final IColeccionServiceForColeccionScheduler coleccionForSchedulerService;
    private static final Logger logger = LoggerFactory.getLogger(ColeccionScheduler.class);

    public ColeccionScheduler(IColeccionServiceForColeccionScheduler coleccionForSchedulerService) {
        this.coleccionForSchedulerService = coleccionForSchedulerService;
    }

    @Scheduled(fixedRate = 3600000)//debe ser cada una hora
    public void actualizarColecciones() {
        coleccionForSchedulerService.actualizarColecciones();
    }
}
