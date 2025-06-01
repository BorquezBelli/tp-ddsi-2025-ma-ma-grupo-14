package dds.ar.utn.agregador.services;

import reactor.core.publisher.Mono;

public interface IHechoForSchedulerService {
    public Mono<Void> actualizarRepositorio();
}
