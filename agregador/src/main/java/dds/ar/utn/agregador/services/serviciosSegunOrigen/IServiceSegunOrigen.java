package dds.ar.utn.agregador.services.serviciosSegunOrigen;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.datos.HechoData;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;
import reactor.core.publisher.Mono;

import java.util.List;
//esta clase abstrae toda logica para ahorrarnos los ifs y switchs
public interface IServiceSegunOrigen {
    //NUNCA ES EN TIEMPO REAL A MENOS QUE LO DIGA EL NOMBRE DEL METODO
    Mono<List<Hecho>> obtenerTodosLosHechosEnTiempoReal(); //similar a getHechosDeFuente
    //aca pedimos a al servicio externo si o si
    List<Hecho> obtenerTodosLosHechos();
    //aca cada origen tiene su estrategia
        // e, d y m obtienen del repo
        // p invoca a obtenerTodosLosHechosEnTiempoReal -> deberemos encargarnos del mono de obtenerhechoentiemporeal
    Hecho obtenerHechoByIdHecho(IdHecho idHecho); //fijate en buscarHechoDTOPorIdAlfanumerico
    //esta es la manera de obtener un hecho por id
            //si es proxy lo pedimos a servicio externo
            //si es e,d,m del repo
    Hecho obtenerHechoByEliminado();
        //como los proxy son en tiempo real, aca no hacemos ningun filtrado-> hacemos obteneTodosLosHechos
    void marcarEliminadoPorIdHecho(IdHecho idHecho);
    void obtenerHechoGuardadoOGenerarSiNoExiste(IdHecho idHecho, HechoData hechoData);
        //los proxy solo generan el hecho a partir del data, ya que ya se pidieron previamente

    //todo como todos comparten el mismo hechorepository, el hecho repository puede hacer findByOrigen

    //otros metodos INTERNOS que NO se exponen en la interfaz
        //  getHechosFromFuente
        //  getHechoFromFuente
        //  deleteFromFuente
}
