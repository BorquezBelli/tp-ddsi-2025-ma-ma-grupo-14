package dds.ar.utn.agregador.schedulers;

import dds.ar.utn.agregador.services.hechos.IHechoServiceForConsensoScheduler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ConsensoScheduler {

    private final IHechoServiceForConsensoScheduler hechoServiceForConsensoScheduler;
    private static final Logger logger = LoggerFactory.getLogger(ConsensoScheduler.class);

    public ConsensoScheduler(IHechoServiceForConsensoScheduler hechoServiceForConsensoScheduler) {
        this.hechoServiceForConsensoScheduler = hechoServiceForConsensoScheduler;
    }

    @Scheduled(fixedRate = 120000) // 2 minutos
    public Void  actualizarConsensos() {
        //return hechoServiceForConsensoScheduler.actualizarConsensos();
        return null;
    }
}
