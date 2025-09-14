package dds.ar.utn.agregador.utils.impl;

import dds.ar.utn.agregador.utils.IServicioEstadisticas;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class ServicioEstadisticas implements IServicioEstadisticas {

    public ServicioEstadisticas() {

    }

    private WebClient webClient;


    @Override
    public Void informarEliminacionDeHecho(String id) {
        return null;// todo uri
    }

    @Override
    public Void informarEliminacionDeColeccion(String id) {
        return null; //todo uri
    }
}
