package dds.ar.utn.proxy.services;

import java.util.List;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;

public interface IHechoService {
    List<HechoOutputDTO> buscarTodosLosHechos();
    boolean eliminar(Long id);
}
