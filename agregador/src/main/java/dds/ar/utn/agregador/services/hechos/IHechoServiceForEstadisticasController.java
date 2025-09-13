package dds.ar.utn.agregador.services.hechos;

import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;

import java.util.List;

public interface IHechoServiceForEstadisticasController {

    List<HechoEstadisticasDTO> informarHechos(String fechaLimiteActualizacion);
}
