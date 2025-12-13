package dds.ar.utn.proxy.models.conversores.impl;

import dds.ar.utn.proxy.models.conversores.IConversorHechoADTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.MultimediaDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.ContenidoMultimedia;
import dds.ar.utn.proxy.models.entities.Hecho;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class ConversorHechoADTO implements IConversorHechoADTO {
    @Override
    public HechoOutputDTO convertirHechoADTO(Hecho hecho){
        HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
        hechoOutputDTO.setId(hecho.getIdSistema());
        hechoOutputDTO.setTitulo(hecho.getTitulo());
        hechoOutputDTO.setDescripcion(hecho.getDescripcion());
        hechoOutputDTO.setCategoria(hecho.getCategoria().getNombre_desnormalizado());
        hechoOutputDTO.setLatitud(hecho.getLatitud());
        hechoOutputDTO.setLongitud(hecho.getLongitud());
        hechoOutputDTO.setProvincia(hecho.getProvincia());
        hechoOutputDTO.setMunicipio(hecho.getMunicipio());
        hechoOutputDTO.setCiudad(hecho.getCiudad());
        hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento().toString());
        hechoOutputDTO.setFechaReporte(hecho.getFechaReporte().toString());
        hechoOutputDTO.setContenidoMultimediaDTO(convertirMultimedia(hecho.getMultimedia()));
        hechoOutputDTO.setTipoDeOrigen(hecho.getOrigen());
        hechoOutputDTO.setIdProxy(hecho.getIdProxy());
        return hechoOutputDTO;
    }

    private Set<MultimediaDTO> convertirMultimedia(Set<ContenidoMultimedia> multimedias){
        Set<MultimediaDTO> multimediaDTOs = new HashSet<>();

        multimedias.forEach(multimedia -> {
            MultimediaDTO multimediaDTO = new MultimediaDTO();
            multimediaDTO.setTipo(multimedia.getTipo());
            multimediaDTO.setPath(multimedia.getPath());
            multimediaDTOs.add(multimediaDTO);
        });

        return multimediaDTOs;
    }
}
