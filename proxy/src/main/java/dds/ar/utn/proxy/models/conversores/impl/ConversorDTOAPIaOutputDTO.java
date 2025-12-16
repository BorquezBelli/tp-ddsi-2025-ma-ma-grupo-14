package dds.ar.utn.proxy.models.conversores.impl;

import dds.ar.utn.proxy.models.conversores.IConversorDTOAPIaOutputDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoAPIDesastresInputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import org.springframework.stereotype.Component;

@Component
public class ConversorDTOAPIaOutputDTO implements IConversorDTOAPIaOutputDTO {
    @Override
    public HechoOutputDTO convertirDTOAPIaOutputDTO(HechoAPIDesastresInputDTO hechoAPIDesastresInputDTO) {
        HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
        hechoOutputDTO.setId(hechoAPIDesastresInputDTO.getId().toString());
        hechoOutputDTO.setTitulo(hechoAPIDesastresInputDTO.getTitulo());
        hechoOutputDTO.setDescripcion(hechoAPIDesastresInputDTO.getDescripcion());
        hechoOutputDTO.setCategoria(hechoAPIDesastresInputDTO.getCategoria());
        hechoOutputDTO.setLatitud(hechoAPIDesastresInputDTO.getLatitud());
        hechoOutputDTO.setLongitud(hechoAPIDesastresInputDTO.getLongitud());
        hechoOutputDTO.setFechaAcontecimiento(hechoAPIDesastresInputDTO.getFecha_hecho());
        hechoOutputDTO.setFechaReporte(hechoAPIDesastresInputDTO.getCreated_at());
        hechoOutputDTO.setTipoDeOrigen(hechoAPIDesastresInputDTO.getOrigen());
        return hechoOutputDTO;
    }
}
