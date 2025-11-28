package dds.ar.utn;

import dds.ar.utn.schedulers.preguntasScheduler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/debug")
public class debugController {
    private final preguntasScheduler scheduler;

    public debugController(preguntasScheduler scheduler) {
        this.scheduler = scheduler;
    }

    @GetMapping("/run")
    public String runScheduler() {
        scheduler.realizarPregunta();
        return "Scheduler ejecutado manualmente!";
    }
}
