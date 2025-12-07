package dds.ar.utn.agregador.services.hechos;

import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoListadoDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoReducidoDTO;


import java.util.List;
import java.util.Set;

public interface IHechoService {

    void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO );
    HechoOutputDTO buscarHechoDTOPorId(String id, Long idFuenteProxy);
    List<HechoListadoDTO> buscarTodosLosHechosActuales(CriteriosInputDTO criteriosInputDTO, List<String> consensosNecesarios);//este es para el visualizador
    List<HechoEstadisticasDTO> informarHechos(String fechaLimiteActualizacion);
    CriteriosInputDTO obtenerCriteriosInputDTO(String categoria, String ciudad, String municipio, String provincia, String tipoDeOrigen, String fechaAcontecimientoDesde, String fechaAcontecimientoHasta, String fechaReporteDesde, String fechaReporteHasta);
    List<HechoReducidoDTO> findAllReducidos();
    List<HechoListadoDTO> findAllDestacados();
}
