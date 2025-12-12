package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForColeccionScheduler;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForConsensoScheduler;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForHechoScheduler;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mock_cronjobs")
public class MockingPostmanController {

    private final IColeccionServiceForColeccionScheduler coleccionForSchedulerService;
    private final IHechoServiceForConsensoScheduler hechoServiceForConsensoScheduler;
    private final IHechoServiceForHechoScheduler hechoService;

    public MockingPostmanController(IColeccionServiceForColeccionScheduler coleccionForSchedulerService,IHechoServiceForConsensoScheduler hechoServiceForConsensoScheduler, IHechoServiceForHechoScheduler hechoService) {
        this.coleccionForSchedulerService = coleccionForSchedulerService;
        this.hechoServiceForConsensoScheduler = hechoServiceForConsensoScheduler;
        this.hechoService = hechoService;
    }
    //NO PROTEGER
    @PostMapping("/actualizar_colecciones")
    public ResponseEntity<Void> actualizarColecciones() {
        coleccionForSchedulerService.actualizarColecciones();
        return ResponseEntity.ok().build();
    }
    //NO PROTEGER
    @PostMapping("/actualizar_consensos")
    public ResponseEntity<Void>  actualizarConsensos() {
        hechoServiceForConsensoScheduler.actualizarConsensos();
        return ResponseEntity.ok().build();
    }
    //NO PROTEGER
    @PostMapping("/actualizar_hechos")
    public ResponseEntity<Void> actualizarRepositorioDeHechos() {
        hechoService.actualizarRepositorio();
        return ResponseEntity.ok().build();
    }


}
