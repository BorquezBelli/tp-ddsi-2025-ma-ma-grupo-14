package dds.ar.utn.estatica.services.impl;

import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.repositories.IHechosRepository;
import dds.ar.utn.estatica.services.IHechosService;
import dds.ar.utn.estatica.services.ISeederService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class HechosService implements IHechosService {
    @Autowired
    private IHechosRepository hechosRepository;

    @Autowired
    private ISeederService seederService;

    @Override
    public List<HechoOutputDTO> buscarTodos() {
        List<Hecho> hechos = hechosRepository.findAll();
        return hechos
                .stream()
                .map(this::hechoOutputDTO)
                .toList();
    }

    private HechoOutputDTO hechoOutputDTO(Hecho hecho) {
        HechoOutputDTO hechoDTO = new HechoOutputDTO();
        hechoDTO.setTitulo(hecho.getTitulo());
        hechoDTO.setDescripcion(hecho.getDescripcion());
        hechoDTO.setCategoria(hecho.getCategoria().getNombre());
        hechoDTO.setLatitud(hecho.getLatitud());
        hechoDTO.setLongitud(hecho.getLongitud());
        hechoDTO.setFecha(hecho.getFecha().toString());
        hechoDTO.setId(hecho.getHechoId());
        hechoDTO.setTipoContenidoMultimedia(hechoDTO.getTipoContenidoMultimedia());
        hechoDTO.setPath(hecho.getPath());
        return hechoDTO;
    }
}
