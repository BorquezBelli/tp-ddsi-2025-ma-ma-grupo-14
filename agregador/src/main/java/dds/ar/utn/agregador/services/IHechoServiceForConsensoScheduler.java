package dds.ar.utn.agregador.services;

import reactor.core.publisher.Mono;

public interface IHechoServiceForConsensoScheduler {

    Mono<Void> actualizarConsensos();
}
