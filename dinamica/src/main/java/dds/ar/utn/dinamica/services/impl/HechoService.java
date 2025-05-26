package dds.ar.utn.dinamica.services.impl;

import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.models.entities.Hecho;
import dds.ar.utn.dinamica.models.repositories.IHechoRepository;
import dds.ar.utn.dinamica.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HechoService implements IHechoService {
    @Autowired
    private IHechoRepository hechoRepository;

    @Override
    public List<HechoOutputDTO> findAll() {
        return this.hechoRepository.findAll().stream().map(this::hechoOutputDTO).toList();
    }

    @Override
    public HechoOutputDTO findById(Long id) {
        return null;
    }

    @Override
    public HechoOutputDTO create(HechoInputDTO hechoInputDTO) {
        return null;
    }

    @Override
    public void delete(Long id) {
    }

    @Override
    public HechoOutputDTO update(Long id, HechoInputDTO hechoInputDTO) {
        return null;
    }


    private HechoOutputDTO hechoOutputDTO(Hecho hecho){
        HechoOutputDTO dto = new HechoOutputDTO();
        dto.setId(hecho.getId());
        dto.setTitulo(hecho.getTitulo());
        dto.setDescripcion(hecho.getDescripcion());
        dto.setCategoria(hecho.getCategoria());
        dto.setLatitud(hecho.getUbicacion().getLatitud());
        dto.setLongitud(hecho.getUbicacion().getLongitud());
        dto.setFecha(hecho.getFecha());
        dto.setTipoContenidoMultimedia(hecho.getContenidoMultimedia().getTipo());
        dto.setPath(hecho.getContenidoMultimedia().getPath());


        return dto;
    }
}
