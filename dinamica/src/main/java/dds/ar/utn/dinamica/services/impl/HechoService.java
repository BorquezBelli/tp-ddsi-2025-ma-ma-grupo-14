package dds.ar.utn.dinamica.services.impl;

import dds.ar.utn.dinamica.models.dtos.externals.output.HechoOutputExternalDTO;
import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.models.entities.ContenidoMultimedia;
import dds.ar.utn.dinamica.models.entities.EstadoHecho;
import dds.ar.utn.dinamica.models.entities.Hecho;
import dds.ar.utn.dinamica.models.entities.Ubicacion;
import dds.ar.utn.dinamica.models.repositories.IContribuyenteRepository;
import dds.ar.utn.dinamica.models.repositories.IHechoRepository;
import dds.ar.utn.dinamica.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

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
        Hecho hecho = this.hechoRepository.findById(id).orElse(null);
        if (hecho == null) {
            return null; //TODO 404 o excepcion personalizada
        }
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public HechoOutputExternalDTO findByIdAgregador(Long id) {
        Hecho hecho = this.hechoRepository.findById(id).orElse(null);
        if (hecho == null) {
            return null; //TODO 404 o excepcion personalizada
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
        Hecho hecho = new Hecho();
        Ubicacion ubicacion = new Ubicacion(); //kiss
        ContenidoMultimedia contenidoMultimedia = new ContenidoMultimedia();
        hecho.setTitulo(hechoInputDTO.getTitulo());
        hecho.setDescripcion(hechoInputDTO.getDescripcion());
        hecho.setCategoria(hechoInputDTO.getCategoria());
        ubicacion.setLongitud(hechoInputDTO.getLongitud());
        ubicacion.setLatitud(hechoInputDTO.getLatitud());
        hecho.setUbicacion(ubicacion);
        hecho.setFechaCreacion(LocalDate.now());
        hecho.setFechaUltimoCambio(LocalDate.now());
        contenidoMultimedia.setTipo(hechoInputDTO.getTipoContenidoMultimedia());
        contenidoMultimedia.setPath(hechoInputDTO.getPath());
        hecho.setContenidoMultimedia(contenidoMultimedia);
        //Si la persona es anonima llevaria este estado y si esta registrada se aprueba directamente?
        hecho.setEstado(EstadoHecho.EN_REVISION);
        hecho.setIdContribuyente(hechoInputDTO.getIdContribuyente());
        this.hechoRepository.create(hecho);
        return this.hechoOutputDTO(hecho);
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
        Hecho hecho = this.hechoRepository.findById(hechoInputDTO.getId()).orElse(null);
        if (hecho == null) { //TODO 404 o excepcion personalizada
            throw new IllegalArgumentException("Hecho con ID: " + hechoInputDTO.getId() + " no encontrado");
        }
        if (hechoInputDTO.getIdContribuyente() == null) {
            throw new IllegalArgumentException("Contribuyente ANONIMO no puede editar un hecho");
        }
        if (!hecho.getContribuyente().getId().equals(hechoInputDTO.getIdContribuyente())) {
            throw new IllegalArgumentException("Son distintos contribuyentes");
        }
        if (hecho.getFechaCreacion().plusDays(diasEdicionHechos).isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("No se puede modificar un hecho creado hace mas de una semana");
        }
        hecho.setTitulo(hechoInputDTO.getTitulo());
        hecho.setDescripcion(hechoInputDTO.getDescripcion());
        hecho.setCategoria(hechoInputDTO.getCategoria());
        hecho.getUbicacion().setLatitud(hechoInputDTO.getLatitud());
        hecho.getUbicacion().setLongitud(hechoInputDTO.getLongitud());
        hecho.setFechaUltimoCambio(LocalDate.now());
        hecho.getContenidoMultimedia().setTipo(hechoInputDTO.getTipoContenidoMultimedia());
        hecho.getContenidoMultimedia().setPath(hechoInputDTO.getPath());
        hecho.setEstado(EstadoHecho.EN_REVISION);

        this.hechoRepository.update(hechoInputDTO.getId(), hecho);
        return this.hechoOutputDTO(hecho);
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
