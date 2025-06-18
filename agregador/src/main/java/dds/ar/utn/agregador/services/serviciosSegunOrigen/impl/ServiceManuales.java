package dds.ar.utn.agregador.services.serviciosSegunOrigen.impl;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.serviciosSegunOrigen.IServiceSegunOrigen;
import reactor.core.publisher.Mono;

import java.util.List;

public class ServiceManuales implements IServiceSegunOrigen {

    private final IHechoRepository hechoRepository;


    public ServiceManuales(IHechoRepository hechoRepository) {
        this.hechoRepository = hechoRepository;
    }

    @Override
    public Mono<List<Hecho>> obtenerTodosLosHechosEnTiempoReal() {
        //logica de obtenerTodosLosHechos
        return Mono.fromCallable(() -> hechoRepository.findByEliminado(false).stream().filter(hecho -> {return hecho.getOrigen() == Origen.Manual;}).toList());
    }

    @Override
    public Hecho obtenerHechoByIdHecho(IdHecho idHecho) {
        return hechoRepository.findById(idHecho);
    }

    @Override
    public void marcarEliminadoPorIdHecho(IdHecho idHecho) {
        hechoRepository.delete(hechoRepository.findById(idHecho));
    }


}
