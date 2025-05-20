package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.dtos.output.ColeccionOutputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.services.IAPIService;
import dds.ar.utn.proxy.services.IColeccionService;
import dds.ar.utn.proxy.services.IMetamapaService;

import java.util.List;

public class ColeccionService implements IColeccionService {
    private final IAPIService apiDesastresNaturalesService;
    private final IMetamapaService metamapaService;

    public ColeccionService(IAPIService apiDesastresNaturalesService, IMetamapaService metamapaService) {
        this.apiDesastresNaturalesService = apiDesastresNaturalesService;
        this.metamapaService = metamapaService;
    }

    @Override
    public List<ColeccionOutputDTO> buscarTodasLasColeccionesDe(String nombreMetamapa) {
        return this.metamapaService.buscarTodasLasColecciones(nombreMetamapa).stream().map(this::convertirColeccionADTO).toList();
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosDeLaColeccionDe(String nombreMetamapa, String handle) {
        return this.metamapaService.buscarHechosDeColeccion(nombreMetamapa , handle).stream().map(this::convertirHechoADTO).toList();
    }

    private ColeccionOutputDTO convertirColeccionADTO(Coleccion coleccion){
        ColeccionOutputDTO coleccionOutputDTO = new ColeccionOutputDTO();
        coleccionOutputDTO.setTitulo(coleccion.getTitulo());
        coleccionOutputDTO.setDescripcion(coleccion.getDescripcion());
        coleccionOutputDTO.setHandle(coleccion.getHandle());
        return coleccionOutputDTO;

    }

    //NOTA: No me gusta que este metodo este repetido aca y en HechoService. TODO pensar solucion
    private HechoOutputDTO convertirHechoADTO(Hecho hecho){
        HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
        hechoOutputDTO.setId(hecho.getIdSistema());
        hechoOutputDTO.setTitulo(hecho.getTitulo());
        hechoOutputDTO.setDescripcion(hecho.getDescripcion());
        hechoOutputDTO.setCategoria(hecho.getCategoria());
        hechoOutputDTO.setLatitud(hecho.getLatitud());
        hechoOutputDTO.setLongitud(hecho.getLongitud());
        hechoOutputDTO.setFecha(hecho.getFecha());
        hechoOutputDTO.setTipoContenidoMultimedia(hecho.getTipoContenidoMultimedia());
        hechoOutputDTO.setPath(hecho.getPath());
        hechoOutputDTO.setOrigen("Proxy");
        return hechoOutputDTO;
    }
}
