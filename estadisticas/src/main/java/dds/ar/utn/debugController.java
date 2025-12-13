package dds.ar.utn;

import dds.ar.utn.schedulers.preguntasScheduler;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/debug")
public class debugController {
    private final preguntasScheduler scheduler;

    public debugController(preguntasScheduler scheduler) {
        this.scheduler = scheduler;
    }

    @PostMapping("/run")
    public ResponseEntity<Void> runScheduler() {
        scheduler.realizarPregunta();
        return ResponseEntity.ok().build();
    }
}
