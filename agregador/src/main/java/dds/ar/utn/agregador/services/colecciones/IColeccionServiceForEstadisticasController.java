package dds.ar.utn.agregador.services.colecciones;

import dds.ar.utn.agregador.models.dto.externals.outputs.ColeccionEstadisticasDTO;

import java.util.List;

public interface IColeccionServiceForEstadisticasController {

     List<ColeccionEstadisticasDTO> informarColecciones(String fechaLimiteCambioDeContenido);
}
