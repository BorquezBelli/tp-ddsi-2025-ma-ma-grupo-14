package dds.ar.utn.dinamica.services.impl;

import dds.ar.utn.dinamica.exceptions.HechoIDInvalidoException;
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
                .map(this::hechoOutputExternalDTO)
                .toList();
    }

    @Override
    public List<HechoOutputExternalDTO> findAllAgregadorModificados() {
        List<Hecho> hechosModificados = this.hechoRepository.findAll()
                .stream()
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
        hecho.setFechaUltimoCambio(LocalDate.now());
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
    public List<HechoOutputExternalDTO> updateAgregador(List<HechoOutputExternalDTO> hechosModificados){
        return hechosModificados.stream()
                .map(dto -> {
                    hechoRepository.findById(dto.getId()).ifPresent(hecho -> {
                        hechoOutputExternalDTO(hecho);
                        hecho.setModificado(true);
                        hecho.setFechaUltimoCambio(LocalDate.now());
                        hechoRepository.update(hecho.getId(), hecho);
                    });
                    return dto;
                }).toList();
    }

    @Override
    public HechoOutputDTO update(HechoInputDTO hechoInputDTO) {
        Hecho hecho = this.hechoRepository.findById(hechoInputDTO.getId()).orElse(null);
        if (hecho == null) { //TODO 404 o excepcion personalizada
            throw new IllegalArgumentException("Hecho con ID: " + hechoInputDTO.getId() + " no encontrado");
        } //Creo q esta verificacion va en el repo
        if (hechoInputDTO.getIdContribuyente() == null) {
            throw new IllegalArgumentException("Contribuyente ANONIMO no puede editar un hecho");
        }
        if (!hecho.getContribuyente().getId().equals(hechoInputDTO.getIdContribuyente())) {
            throw new IllegalArgumentException("Son distintos contribuyentes");
        }
        if (hecho.getFechaCreacion().plusDays(diasEdicionHechos).isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("No se puede modificar un hecho creado hace mas de una semana");
        }

        hecho = this.hechoFromInputDTO(hechoInputDTO);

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
        dto.setEliminado(hecho.getEliminado()); //suponiendo q uso el mismo DTO para input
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
}
