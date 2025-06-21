package dds.ar.utn.agregador.services;

import reactor.core.publisher.Mono;

public interface IHechoServiceForHechoScheduler {
    public Mono<Void> actualizarRepositorio();
}
