package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IHechoService {

    public Mono<List<HechoOutputDTO>> findAllHechosDTO();//este es para el visualizador
    //todo ojo, deberiamos poder obtener todos los hechos segun varias condiciones, por eliminado, todos
    //pensarlo bien, porque en verdad pueden haber muchos filtros
    //ahora dejamos la funcion para obtener todos los hechos no eliminados nuestros y los que nos pase la proxy(depende de la fuente si nos pasa todos los eliminados o no)
        //pero pensar una manera de hacer para todos los filtros sin repetir logica,
        //utilizar ICondicion? puede funcionar, dijimos que era para los filtros y toda la bola
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO );
    public HechoOutputDTO findById(String id);
    public HechoOutputDTO crearManualmente(HechoInputDTO hechoInputDTO);
    public void eliminar(String id);
    public void save(Hecho hecho);
    public Mono<Void> actualizarRepositorio();
    public List<Hecho> findAllFromRepository();
    public Mono<List<Hecho>> findAllHechos();
}
