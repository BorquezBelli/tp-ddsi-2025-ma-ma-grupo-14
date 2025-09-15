package dds.ar.utn.proxy.models.conversores;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.MultimediaDTO;
import dds.ar.utn.proxy.models.dtos.output.SolicitudDeEliminacionOutputDTO;
import dds.ar.utn.proxy.models.entities.ContenidoMultimedia;
import dds.ar.utn.proxy.models.entities.SolicitudDeEliminacion;

public interface IConversorMultimediaDTOaMultimedia {
    ContenidoMultimedia convertirMultimediaDTOaMultimedia(MultimediaDTO multimediaDTO);

}
