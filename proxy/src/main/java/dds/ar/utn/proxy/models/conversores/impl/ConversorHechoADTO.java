package dds.ar.utn.proxy.models.conversores.impl;

import dds.ar.utn.proxy.models.conversores.IConversorHechoADTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import org.springframework.stereotype.Component;

@Component
public class ConversorHechoADTO implements IConversorHechoADTO {
    @Override
    public HechoOutputDTO convertirHechoADTO(Hecho hecho){
        HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
        hechoOutputDTO.setTitulo(hecho.getTitulo());
        hechoOutputDTO.setDescripcion(hecho.getDescripcion());
        hechoOutputDTO.setCategoria(hecho.getCategoria());
        hechoOutputDTO.setLatitud(hecho.getLatitud());
        hechoOutputDTO.setLongitud(hecho.getLongitud());
        hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
        hechoOutputDTO.setFechaReporte(hecho.getFechaReporte());
        hechoOutputDTO.setId(hecho.getIdSistema());
        hechoOutputDTO.setTipoContenidoMultimedia(hecho.getTipoContenidoMultimedia());
        hechoOutputDTO.setPath(hecho.getPath());
        hechoOutputDTO.setNombreDeFuente(hecho.getIdDeLaFuente());
        hechoOutputDTO.setConsensos(hecho.getConsensos());
        hechoOutputDTO.setTipoDeFuente(hecho.getTipoDeFuente());
        return hechoOutputDTO;
    }
}
