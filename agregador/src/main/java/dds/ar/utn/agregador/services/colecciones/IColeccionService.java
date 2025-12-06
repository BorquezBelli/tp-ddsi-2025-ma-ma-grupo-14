package dds.ar.utn.agregador.services.colecciones;

import dds.ar.utn.agregador.models.dto.externals.outputs.ColeccionEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoListadoDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarColeccionOutputDTO;

import java.util.List;

public interface IColeccionService {

    List<MostrarColeccionOutputDTO> findAll();
    ColeccionOutputDTO findById(String id);
    MostrarColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO);
    void eliminar(String id, Long idFuenteProxy);
    List<HechoListadoDTO> navegarColeccion(String id, Long idFuenteProxy , String modoDeNavegacion, CriteriosInputDTO filtros);
    CriteriosInputDTO obtenerCriteriosInputDTO( String categoria,  String ciudad, String municipio, String provincia,String tipoDeOrigen, String fechaAcontecimientoDesde, String fechaAcontecimientoHasta, String fechaReporteDesde, String fechaReporteHasta);
    MostrarColeccionOutputDTO editar(String id, ColeccionInputDTO coleccionInputDTO);
    List<ColeccionEstadisticasDTO> informarColecciones(String fechaLimiteCambioDeContenido);
    List<MostrarColeccionOutputDTO> findAllDestacadas();
}
