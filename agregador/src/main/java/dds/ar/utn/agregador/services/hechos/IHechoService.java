package dds.ar.utn.agregador.services.hechos;

import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IHechoService {


    //todo ojo, deberiamos poder obtener todos los hechos segun varias condiciones, por eliminado, todos
    //pensarlo bien, porque en verdad pueden haber muchos filtros
    //ahora dejamos la funcion para obtener todos los hechos no eliminados nuestros y los que nos pase la proxy(depende de la fuente si nos pasa todos los eliminados o no)
        //pero pensar una manera de hacer para todos los filtros sin repetir logica,
        //utilizar ICondicion? puede funcionar, dijimos que era para los filtros y toda la bola

    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO );
    public HechoOutputDTO buscarHechoDTOPorId(String id);
    public HechoOutputDTO crearHechoManualmente(HechoInputDTO hechoInputDTO);
    public Mono<List<HechoOutputDTO>> buscarTodosLosHechosDTOActuales();//este es para el visualizador
    //buscar hechos persistidos y filtrar por eliminado
    //buscar hechos no persistidos (origen metamapa)


}
