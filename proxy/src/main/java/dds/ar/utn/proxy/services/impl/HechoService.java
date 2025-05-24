package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import dds.ar.utn.proxy.services.IAPIService;
import dds.ar.utn.proxy.services.IHechoService;
import dds.ar.utn.proxy.services.IMetamapaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HechoService implements IHechoService {

    private final IHechoRepository hechoRepository;
    private final IAPIService apiDesastresNaturalesService;
    private final IMetamapaService metamapaService;

    public HechoService(IHechoRepository hechoRepository,
                        IAPIService apiDesastresNaturalesService, IMetamapaService metamapaService) {

        this.hechoRepository = hechoRepository;
        this.apiDesastresNaturalesService = apiDesastresNaturalesService;
        this.metamapaService = metamapaService;
    }


    @Override
    public List<HechoOutputDTO> buscarTodosLosHechos(){
        this.metamapaService.buscarTodosLosHechos();
        this.apiDesastresNaturalesService.buscarTodosLosHechos();
        return hechoRepository.findAll().stream().map(this::convertirHechosADTOs).toList();
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosFiltrando(String categoria,
                                                              String fecha_reporte_desde,
                                                              String fecha_reporte_hasta,
                                                              String fecha_acontecimiento_desde,
                                                              String fecha_acontecimiento_hasta,
                                                              String ubicacion) {
        this.metamapaService.buscarTodosLosHechosFiltrando(categoria, fecha_reporte_desde,fecha_reporte_hasta,fecha_acontecimiento_desde,fecha_acontecimiento_hasta,ubicacion);
        return hechoRepository.findAll().stream().map(this::convertirHechosADTOs).toList(); //ESTO VA A TENER QUE CAMBIAR
    }

    @Override
    public boolean eliminar(Long id) {
        return this.hechoRepository.delete(id);
    }


    private HechoOutputDTO convertirHechosADTOs(Hecho hecho){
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
        hechoOutputDTO.setOrigen('p');
        return hechoOutputDTO;
    }
}
