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
        for (Hecho hecho : hechos) {
            hechosRepository.mark(hecho.getId(),"nonuevo");
        }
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
        Hecho hecho = Hecho.builder()
                .titulo(hechoInputDTO.getTitulo())
                .descripcion(hechoInputDTO.getDescripcion())
                .categoria(hechoInputDTO.getCategoria())
                .ubicacion(new Ubicacion(hechoInputDTO.getLatitud(), hechoInputDTO.getLongitud()))
                .fecha(LocalDate.parse(hechoInputDTO.getFecha()))
                .build();
        this.hechosRepository.save(hecho);
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public void eliminar(Long id) {
        Hecho hecho = this.hechosRepository.findById(id);
        if (hecho != null) {
            this.hechosRepository.mark(id,"eliminado");
            this.hechosRepository.delete(id);
        }
    }

    private HechoOutputDTO hechoOutputDTO(Hecho hecho) {
        return HechoOutputDTO.builder()
                .titulo(hecho.getTitulo())
                .descripcion(hecho.getDescripcion())
                .categoria(hecho.getCategoria())
                .latitud(hecho.getLatitud())
                .longitud(hecho.getLongitud())
                .fecha(hecho.getFecha().toString())
                .id(hecho.getId())
                .tipoContenidoMultimedia(hecho.getTipoContenidoMultimedia().toString())
                .path(hecho.getPath())
                .build();
    }
}
