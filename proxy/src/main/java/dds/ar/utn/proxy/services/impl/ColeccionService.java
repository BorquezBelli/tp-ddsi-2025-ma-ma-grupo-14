package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.conversores.IConversorHechoADTO;
import dds.ar.utn.proxy.models.conversores.impl.ConversorHechoADTO;
import dds.ar.utn.proxy.models.dtos.output.ColeccionOutputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.services.IAPIService;
import dds.ar.utn.proxy.services.IColeccionService;
import dds.ar.utn.proxy.services.IMetamapaService;

import java.util.List;

public class ColeccionService implements IColeccionService {
    private final IMetamapaService metamapaService;
    private final IConversorHechoADTO conversorHechoADTO;

    public ColeccionService(IMetamapaService metamapaService, IConversorHechoADTO conversorHechoADTO) {
        this.metamapaService = metamapaService;
        this.conversorHechoADTO = conversorHechoADTO;
    }

    @Override
    public List<ColeccionOutputDTO> buscarTodasLasColeccionesDe(String nombreMetamapa) {
        return this.metamapaService.buscarTodasLasColecciones(nombreMetamapa).stream().map(this::convertirColeccionADTO).toList();
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosDeLaColeccionDe(String nombreMetamapa, String handle) {
        return this.metamapaService.buscarHechosDeColeccion(nombreMetamapa , handle).stream().map(conversorHechoADTO::convertirHechoADTO).toList();
    }

    private ColeccionOutputDTO convertirColeccionADTO(Coleccion coleccion){
        ColeccionOutputDTO coleccionOutputDTO = new ColeccionOutputDTO();
        coleccionOutputDTO.setTitulo(coleccion.getTitulo());
        coleccionOutputDTO.setDescripcion(coleccion.getDescripcion());
        coleccionOutputDTO.setHandle(coleccion.getHandle());
        return coleccionOutputDTO;

    }
}
