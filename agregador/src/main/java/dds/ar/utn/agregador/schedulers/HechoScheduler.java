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

    @Scheduled(fixedRate = 1800000) //CADA MEDIA HORA
    public Void actualizarRepositorioDeHechos() {
          // return hechoService.actualizarRepositorio();
        return null;
    }


}

//recorda que los periodos los podemos obtener en el properties