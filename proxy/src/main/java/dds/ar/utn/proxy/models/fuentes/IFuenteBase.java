package dds.ar.utn.proxy.models.fuentes;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoAPIDesastresInputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;

import java.util.List;

public interface IFuenteBase {
    List<HechoOutputDTO> buscarTodosLosHechos();
}
