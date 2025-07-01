package dds.ar.utn.agregador.services.hechos;

import reactor.core.publisher.Mono;

public interface IHechoServiceForHechoScheduler {
    public Mono<Void> actualizarRepositorio();
}
