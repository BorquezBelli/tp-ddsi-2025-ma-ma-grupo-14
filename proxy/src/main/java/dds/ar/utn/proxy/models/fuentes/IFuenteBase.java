package dds.ar.utn.proxy.models.fuentes;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.entities.Hecho;

import java.util.List;

public interface IFuenteBase {
    List<HechoServiciosExternosDTO> buscarTodosLosHechos();
    List<HechoServiciosExternosDTO>  buscarTodosLosHechosDe(String tipoDeFuente);
    List<HechoServiciosExternosDTO> buscarTodosLosHechosDeLaFuente(String tipoDeFuente, String idFuente);
}
