package dds.ar.utn.agregador.services.colecciones;

import reactor.core.publisher.Mono;

public interface IColeccionServiceForColeccionScheduler {
    public Mono<Void> actualizarColecciones();
}
