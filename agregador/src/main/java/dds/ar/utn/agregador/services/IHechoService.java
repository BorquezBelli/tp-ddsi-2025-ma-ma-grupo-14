package dds.ar.utn.agregador.services;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IHechoService {


    //todo ojo, deberiamos poder obtener todos los hechos segun varias condiciones, por eliminado, todos
    //pensarlo bien, porque en verdad pueden haber muchos filtros
    //ahora dejamos la funcion para obtener todos los hechos no eliminados nuestros y los que nos pase la proxy(depende de la fuente si nos pasa todos los eliminados o no)
        //pero pensar una manera de hacer para todos los filtros sin repetir logica,
        //utilizar ICondicion? puede funcionar, dijimos que era para los filtros y toda la bola
    public void etiquetar(String idAlfanumerico, EtiquetaInputDTO etiquetaOutputDTO );
    public HechoOutputDTO findHechoDTOByIdAlfanumerico(String idAlfanumerico);
    public HechoOutputDTO crearManualmente(HechoInputDTO hechoInputDTO);
    public void deleteById(String idAlfanumerico);//en realidad no deletea un hecho, solo lo marca como eliminado
    //actuales: no eliminados
    public Mono<List<HechoOutputDTO>> findAllHechosDTOActuales();//este es para el visualizador
    /*(!)*/public Mono<List<Hecho>> findAllHechosActuales();
    public Mono<Void> actualizarRepositorio();
    /*(!)*/public List<Hecho> findAllHechosFromRepository();//obtiene manuales, dinamicos y estaticos

}
