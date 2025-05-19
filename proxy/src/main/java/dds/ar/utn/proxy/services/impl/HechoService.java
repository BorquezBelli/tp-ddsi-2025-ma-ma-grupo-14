package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import dds.ar.utn.proxy.services.IAPIDesastresNaturalesService;
import dds.ar.utn.proxy.services.IHechoService;
import dds.ar.utn.proxy.services.IMetamapaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HechoService implements IHechoService {

    private final IHechoRepository hechoRepository;
    private final IAPIDesastresNaturalesService apiDesastresNaturalesService;
    private final IMetamapaService metamapaService;

    public HechoService(IHechoRepository hechoRepository,
                        IAPIDesastresNaturalesService apiDesastresNaturalesService, IMetamapaService metamapaService) {

        this.hechoRepository = hechoRepository;
        this.apiDesastresNaturalesService = apiDesastresNaturalesService;
        this.metamapaService = metamapaService;
    }


    @Override
    public List<HechoOutputDTO> buscarTodos(){
        this.metamapaService.buscarTodos();
        this.apiDesastresNaturalesService.buscarTodos();
        return hechoRepository.findAll().stream().map(this::convertirHechosADTOs).toList();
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
        hechoOutputDTO.setOrigen("Proxy");
        return hechoOutputDTO;
    }
}
