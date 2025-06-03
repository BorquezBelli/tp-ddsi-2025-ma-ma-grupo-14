package dds.ar.utn.agregador.services.serviciosSegunOrigen.impl;

import dds.ar.utn.agregador.models.dto.externals.inputs.HechoInputDTOExternal;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.datos.HechoData;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.serviciosSegunOrigen.IServiceSegunOrigen;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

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
        Hecho hecho = hechoRepository.findById(idHecho);
        if(hecho ==null)
            throw new HechoInvalidoException("No existe hecho en repositorio de hechos");
        return hecho;
    }

    @Override
    public void marcarEliminadoPorIdHecho(IdHecho idHecho) {
        hechoRepository.delete(hechoRepository.findById(idHecho));
    }


}
