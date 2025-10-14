package dds.ar.utn.proxy.models.conversores.impl;

import dds.ar.utn.proxy.models.conversores.IConversorMultimediaDTOaMultimedia;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.MultimediaDTO;
import dds.ar.utn.proxy.models.entities.ContenidoMultimedia;
import org.springframework.stereotype.Component;

@Component
public class ConversorMultimediaDTOaMultimedia implements IConversorMultimediaDTOaMultimedia {
    @Override
    public ContenidoMultimedia convertirMultimediaDTOaMultimedia(MultimediaDTO multimediaDTO) {
        ContenidoMultimedia contenidoMultimedia = ContenidoMultimedia.of(
                multimediaDTO.getTipo(),
                multimediaDTO.getPath()
        );
        return contenidoMultimedia;
    }
}
