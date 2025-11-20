package dds.ar.utn.agregador.controllers;

import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForColeccionScheduler;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForConsensoScheduler;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForHechoScheduler;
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

    @PostMapping("/actualizar_colecciones")
    public void actualizarColecciones() {
        coleccionForSchedulerService.actualizarColecciones();
    }

    @PostMapping("/actualizar_consensos")
    public Void  actualizarConsensos() {
        return hechoServiceForConsensoScheduler.actualizarConsensos();
    }

    @PostMapping("/actualizar_hechos")
    public Void actualizarRepositorioDeHechos() {
        return hechoService.actualizarRepositorio();
    }


}
