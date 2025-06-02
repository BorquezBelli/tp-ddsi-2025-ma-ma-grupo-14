package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IHechoForColeccionService {
    public List<Hecho> buscarTodosLosHechosDelRepositorioNoEliminados();//obtiene manuales, dinamicos y estaticos
    public Mono<List<Hecho>> buscarTodosLosHechosActuales();
}