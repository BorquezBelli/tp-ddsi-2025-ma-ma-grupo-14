package dds.ar.utn.dinamica.services.impl;

import dds.ar.utn.dinamica.exceptions.HechoIDInvalidoException;
import dds.ar.utn.dinamica.models.dtos.externals.input.ComparacionHechoDTO;
import dds.ar.utn.dinamica.models.dtos.externals.output.HechoOutputExternalDTO;
import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.models.entities.EstadoHecho;
import dds.ar.utn.dinamica.models.entities.Hecho;
import dds.ar.utn.dinamica.models.repositories.IContribuyenteRepository;
import dds.ar.utn.dinamica.models.repositories.IHechoRepository;
import dds.ar.utn.dinamica.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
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
        Hecho hecho = buscarPorIdInterno(id);
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public HechoOutputExternalDTO findByIdAgregador(Long id) {
        Hecho hecho = buscarPorIdInterno(id);
        return this.hechoOutputExternalDTO(hecho);
    }

    @Override
    public List<HechoOutputExternalDTO> findAllAgregador() {
        return this.hechoRepository.findAll()
                .stream()
                .filter(hecho -> !hecho.getEliminado())
                .map(this::hechoOutputExternalDTO)
                .toList();
    }

    @Override
    public List<HechoOutputExternalDTO> findAllAgregadorModificados() {
        List<Hecho> hechosModificados = this.hechoRepository.findAll()
                .stream()
                .filter(hecho -> !hecho.getEliminado())
                .filter(Hecho::getModificado)
                .toList();

        hechosModificados.forEach(hecho -> {
            hecho.setModificado(false);
            this.hechoRepository.update(hecho.getId(), hecho);
        });
        return hechosModificados.stream()
                .map(this::hechoOutputExternalDTO)
                .toList();
    }

    @Override
    public HechoOutputDTO create(HechoInputDTO hechoInputDTO) {
        Hecho hecho = this.hechoFromInputDTO(hechoInputDTO);
        hecho.setFechaCreacion(LocalDate.now());
        hecho.setFechaUltimoCambio(LocalDateTime.now());
        //Si la persona es anonima lleva estado EN_REVISION y si esta registrada se aprueba directamente?
        hecho.setEstado(EstadoHecho.EN_REVISION);
        hecho.setIdContribuyente(hechoInputDTO.getIdContribuyente());
        this.hechoRepository.create(hecho);
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public void softDelete(Long id){
        Hecho hecho = buscarPorIdInterno(id);
        hecho.setEliminado(true); //marcar como eliminado no se considera una modificación de informacion
        this.hechoRepository.update(hecho.getId(), hecho);

    }

    @Override
    public void delete(Long id) {
        Hecho hecho = this.hechoRepository.findById(id).orElse(null);
        if (hecho != null) {
            this.hechoRepository.delete(hecho);
        } else {
            throw new IllegalArgumentException("Hecho con ID: " + id + " no encontrado");
        }
    }

    @Value("${dias.edicion.hechos}")
    private Integer diasEdicionHechos;

    @Override
    public HechoOutputDTO update(HechoInputDTO hechoInputDTO) {
        Hecho hecho = buscarPorIdInterno(hechoInputDTO.getId());
        if (hechoInputDTO.getIdContribuyente() == null) {
            throw new IllegalArgumentException("Contribuyente ANONIMO no puede editar un hecho");
        }
        if (!hecho.getContribuyente().getId().equals(hechoInputDTO.getIdContribuyente())) {
            throw new IllegalArgumentException("Son distintos contribuyentes");
        }
        if (hecho.getFechaCreacion().plusDays(diasEdicionHechos).isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("No se puede modificar un hecho creado hace mas de una semana");
        }
        this.hechoRepository.update(hechoInputDTO.getId(), hecho);
        return this.hechoOutputDTO(hecho);
    }
    /* AUXILIAR METHODS */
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
        dto.setIdDeHechoEnFuente(hecho.getId());
        dto.setTitulo(hecho.getTitulo());
        dto.setDescripcion(hecho.getDescripcion());
        dto.setCategoria(hecho.getCategoria());
        dto.setLatitud(hecho.getUbicacion().getLatitud());
        dto.setLongitud(hecho.getUbicacion().getLongitud());
        dto.setFechaAcontecimiento(hecho.getFechaAcontecimiento().toString());
        dto.setFechaReporte(hecho.getFechaCreacion().toString());
        dto.setTipoContenidoMultimedia(hecho.getContenidoMultimedia().getTipo());
        dto.setPath(hecho.getContenidoMultimedia().getPath());
        dto.setNombreDeOrigen("Dinamica");
        dto.setConsensos(Collections.emptyList()); // No hay consensos
        dto.setTipoDeOrigen("CONTRIBUYENTE");
        return dto;
    }

    private Hecho hechoFromInputDTO(HechoInputDTO hechoInputDTO) {
        Hecho hecho = new Hecho();
        hecho.setTitulo(hechoInputDTO.getTitulo());
        hecho.setDescripcion(hechoInputDTO.getDescripcion());
        hecho.setCategoria(hechoInputDTO.getCategoria());
        hecho.getUbicacion().setLatitud(hechoInputDTO.getLatitud());
        hecho.getUbicacion().setLongitud(hechoInputDTO.getLongitud());
        hecho.getContenidoMultimedia().setTipo(hechoInputDTO.getTipoContenidoMultimedia());
        hecho.getContenidoMultimedia().setPath(hechoInputDTO.getPath());
        hecho.setEstado(EstadoHecho.EN_REVISION);
        return hecho;
    }

    private Hecho buscarPorIdInterno(Long id) {
        if (id == null) {
            throw new HechoIDInvalidoException("El ID enviado es null");
        }
        return this.hechoRepository.findById(id)
                .orElseThrow(() -> new HechoIDInvalidoException("Hecho con ID: " + id + " no encontrado"));
    }

    private Hecho hechoFromComparacionHechoDTO(ComparacionHechoDTO comparacionHechoDTO) {
        Hecho hecho = new Hecho();
        hecho.setTitulo(comparacionHechoDTO.getTitulo());
        hecho.setDescripcion(comparacionHechoDTO.getDescripcion());
        hecho.setCategoria(comparacionHechoDTO.getCategoria());
        hecho.getUbicacion().setLatitud(comparacionHechoDTO.getLatitud());
        hecho.getUbicacion().setLongitud(comparacionHechoDTO.getLongitud());
        hecho.setFechaAcontecimiento(LocalDateTime.parse(comparacionHechoDTO.getFechaDeAcontecimiento())); //TODO: ponerse de acuerdo con el formato de fecha
        return hecho;
    }
}
