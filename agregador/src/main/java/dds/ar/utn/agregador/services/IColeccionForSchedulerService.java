package dds.ar.utn.agregador.services;

import reactor.core.publisher.Mono;

public interface IColeccionForSchedulerService {
    public Mono<Void> actualizarColecciones();
}
