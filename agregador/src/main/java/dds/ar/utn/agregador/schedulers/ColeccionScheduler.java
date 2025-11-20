package dds.ar.utn.agregador.schedulers;

import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForColeccionScheduler;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ColeccionScheduler {

    private final IColeccionServiceForColeccionScheduler coleccionForSchedulerService;


    public ColeccionScheduler(IColeccionServiceForColeccionScheduler coleccionForSchedulerService) {
        this.coleccionForSchedulerService = coleccionForSchedulerService;
    }

    @Scheduled(fixedRate = 3600000)//debe ser cada una hora
    public void actualizarColecciones() {
        coleccionForSchedulerService.actualizarColecciones();
    }
}
