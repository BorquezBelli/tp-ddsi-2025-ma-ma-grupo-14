package dds.ar.utn.utils;

import dds.ar.utn.models.dtos.input.ColeccionInputDTO;
import dds.ar.utn.models.dtos.input.HechoInputDTO;
import dds.ar.utn.models.dtos.input.SolicitudInputDTO;

import java.util.List;

public interface IAgregadorClient {
    List<HechoInputDTO> traerHechos();
    List<ColeccionInputDTO> traerColecciones();
    List<SolicitudInputDTO> traerSolicitudes();
}
