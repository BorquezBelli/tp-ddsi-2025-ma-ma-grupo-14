package dds.ar.utn.estatica.services.impl;

import dds.ar.utn.estatica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.estatica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.entities.Ubicacion;
import dds.ar.utn.estatica.models.repositories.IHechosRepository;
import dds.ar.utn.estatica.services.IHechosService;
import dds.ar.utn.estatica.services.ISeederService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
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
                .filter(hecho -> hecho.getEliminado() == false)
                .map(this::hechoOutputDTO)
                .toList();
    }

    @Override
    public HechoOutputDTO buscarPorId(Long id) {
        Hecho hecho = this.hechosRepository.findById(id);
        if (hecho == null) {
            return null;
        }
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO) {
        Hecho hecho = new Hecho();
        hecho.setTitulo(hechoInputDTO.getTitulo());
        hecho.setDescripcion(hechoInputDTO.getDescripcion());
        hecho.setCategoria(hechoInputDTO.getCategoria());
        hecho.setUbicacion(new Ubicacion(hechoInputDTO.getLatitud(),hechoInputDTO.getLongitud()));
        hecho.setFecha(LocalDate.parse(hechoInputDTO.getFecha()));

        this.hechosRepository.save(hecho);
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public void eliminar(Long id) {
        Hecho hecho = this.hechosRepository.findById(id);
        if (hecho != null) {
            this.hechosRepository.mark(id);
            this.hechosRepository.delete(id);
        }
    }

    private HechoOutputDTO hechoOutputDTO(Hecho hecho) {
        HechoOutputDTO hechoDTO = new HechoOutputDTO();
        hechoDTO.setTitulo(hecho.getTitulo());
        hechoDTO.setDescripcion(hecho.getDescripcion());
        hechoDTO.setCategoria(hecho.getCategoria());
        hechoDTO.setLatitud(hecho.getLatitud());
        hechoDTO.setLongitud(hecho.getLongitud());
        hechoDTO.setFecha(hecho.getFecha().toString());
        hechoDTO.setId(hecho.getId());
        hechoDTO.setTipoContenidoMultimedia(hechoDTO.getTipoContenidoMultimedia());
        hechoDTO.setPath(hecho.getPath());
        return hechoDTO;
    }

}
