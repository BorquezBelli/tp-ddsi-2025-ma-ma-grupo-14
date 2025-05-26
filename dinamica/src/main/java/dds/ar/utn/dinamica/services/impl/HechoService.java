package dds.ar.utn.dinamica.services.impl;

import dds.ar.utn.dinamica.models.dtos.externals.output.HechoOutputExternalDTO;
import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.models.entities.Hecho;
import dds.ar.utn.dinamica.models.repositories.IContribuyenteRepository;
import dds.ar.utn.dinamica.models.repositories.IHechoRepository;
import dds.ar.utn.dinamica.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class HechoService implements IHechoService {
    @Autowired
    private IHechoRepository hechoRepository;
    @Autowired
    private IContribuyenteRepository contribuyenteRepository;

    @Override
    public List<HechoOutputDTO> findAllAdmin() {
        return this.hechoRepository.findAll()
                .stream()
                .map(this::hechoOutputDTO)
                .toList();
    }

    @Override
    public HechoOutputDTO findByIdAdmin(Long id) {
        Hecho hecho = this.hechoRepository.findById(id);
        if (hecho == null) {
            return null;
        }
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public HechoOutputExternalDTO findByIdAgregador(Long id) {
        Hecho hecho = this.hechoRepository.findById(id);
        if (hecho == null) {
            return null; // se puede hacer un or throw an exception
        }
        return this.hechoOutputExternalDTO(hecho);
    }

    @Override
    public List<HechoOutputExternalDTO> findAllAgregador() {
        return this.hechoRepository.findAll()
                .stream()
                .map(this::hechoOutputExternalDTO)
                .toList();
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

    private HechoOutputDTO hechoOutputDTO(Hecho hecho) {
        HechoOutputDTO dto = new HechoOutputDTO();
        dto.setId(hecho.getId());
        dto.setTitulo(hecho.getTitulo());
        dto.setDescripcion(hecho.getDescripcion());
        dto.setCategoria(hecho.getCategoria());
        dto.setLatitud(hecho.getUbicacion().getLatitud());
        dto.setLongitud(hecho.getUbicacion().getLongitud());
        dto.setFechaCreacion(hecho.getFechaCreacion());
        dto.setFechaUltimoCambio(hecho.getFechaUltimoCambio());
        dto.setTipoContenidoMultimedia(hecho.getContenidoMultimedia().getTipo());
        dto.setPath(hecho.getContenidoMultimedia().getPath());
        dto.setEstado(hecho.getEstado());
        dto.setIdContribuyente(hecho.getContribuyente() != null ? hecho.getContribuyente().getId() : null);
        return dto;
    }

    private HechoOutputExternalDTO hechoOutputExternalDTO(Hecho hecho){
        HechoOutputExternalDTO dto = new HechoOutputExternalDTO();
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
