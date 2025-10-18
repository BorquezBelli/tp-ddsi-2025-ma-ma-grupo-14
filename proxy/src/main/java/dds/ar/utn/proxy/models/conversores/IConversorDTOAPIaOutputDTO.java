package dds.ar.utn.proxy.models.conversores;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoAPIDesastresInputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;

public interface IConversorDTOAPIaOutputDTO {
    HechoOutputDTO convertirDTOAPIaOutputDTO(HechoAPIDesastresInputDTO hechoAPIDesastresInputDTO);
}
