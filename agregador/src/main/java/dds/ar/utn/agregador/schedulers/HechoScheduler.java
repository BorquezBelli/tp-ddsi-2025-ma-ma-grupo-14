package dds.ar.utn.agregador.schedulers;


import dds.ar.utn.agregador.services.hechos.IHechoServiceForHechoScheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class HechoScheduler {

    private final IHechoServiceForHechoScheduler hechoService;
    private static final Logger logger = LoggerFactory.getLogger(HechoScheduler.class);

    public HechoScheduler(IHechoServiceForHechoScheduler hechoService) {
        this.hechoService = hechoService;
    }

    @Scheduled(fixedRate = 3600000)//el periodo debe ser de mas o menos de una hora?
    public void actualizarRepositorioDeHechos() {
        hechoService.actualizarRepositorio()//este procesa sincronicamente
                .doOnSuccess(v -> logger.info("Repositorio de hechos actualizado"))
                .doOnError(e -> logger.error("Error en la actualización de repositorio de hechos {}", e.getMessage()))
                .subscribe();
    }


}

//recorda que los periodos los podemos obtener en el properties