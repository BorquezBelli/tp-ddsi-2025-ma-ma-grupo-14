package dds.ar.utn.dinamica.services.impl;

import dds.ar.utn.dinamica.exceptions.HechoIDInvalidoException;
import dds.ar.utn.dinamica.models.dtos.externals.input.ComparacionHechoDTO;
import dds.ar.utn.dinamica.models.dtos.externals.output.HechoOutputExternalDTO;
import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.models.dtos.MultimediaDTO;
import dds.ar.utn.dinamica.models.entities.ContenidoMultimedia;
import dds.ar.utn.dinamica.models.entities.EstadoHecho;
import dds.ar.utn.dinamica.models.entities.Hecho;
import dds.ar.utn.dinamica.models.repositories.ICategoriaRepository;
import dds.ar.utn.dinamica.models.repositories.IContribuyenteRepository;
import dds.ar.utn.dinamica.models.repositories.IHechoRepository;
import dds.ar.utn.dinamica.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class HechoService implements IHechoService {
    @Autowired
    private IHechoRepository hechoRepository;
    @Autowired
    private IContribuyenteRepository contribuyenteRepository;
    @Autowired
    private ICategoriaRepository categoriaRepository;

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
                .filter(hecho -> !hecho.getActivo())
                .map(this::hechoOutputExternalDTO)
                .toList();
    }

    @Override
    public List<HechoOutputExternalDTO> findAllAgregadorModificados() {
        List<Hecho> hechosModificados = this.hechoRepository.findAll()
                .stream()
                .filter(hecho -> !hecho.getActivo())
                .filter(Hecho::getModificado)
                .toList();

        hechosModificados.forEach(hecho -> {
            hecho.setModificado(false);
            this.hechoRepository.save(hecho);
        });
        return hechosModificados.stream()
                .map(this::hechoOutputExternalDTO)
                .toList();
    }

    @Override
    public HechoOutputDTO create(HechoInputDTO hechoInputDTO) {
        Hecho hecho = this.hechoFromInputDTO(hechoInputDTO);
        hecho.setFechaCreacion(LocalDate.now());
        hecho.setFechaModificacion(LocalDateTime.now());
        //Si la persona es anonima lleva estado EN_REVISION y si esta registrada se aprueba directamente?
        hecho.setEstado(EstadoHecho.EN_REVISION);
        hecho.setIdContribuyente(hechoInputDTO.getIdContribuyente());
        this.hechoRepository.save(hecho);
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public void softDelete(Long id){
        Hecho hecho = buscarPorIdInterno(id);
        hecho.setActivo(false); //marcar como eliminado no se considera una modificación de informacion
        this.hechoRepository.save(hecho);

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
    public HechoOutputDTO update(Long id, HechoInputDTO hechoInputDTO) {
        Hecho hecho = buscarPorIdInterno(id/*hechoInputDTO.getId()*/);
        if (hechoInputDTO.getIdContribuyente() == null) {
            throw new IllegalArgumentException("Contribuyente ANONIMO no puede editar un hecho");
        }
        if (!hecho.getContribuyente().getId().equals(hechoInputDTO.getIdContribuyente())) {
            throw new IllegalArgumentException("Son distintos contribuyentes");
        }
        if (hecho.getFechaCreacion().plusDays(diasEdicionHechos).isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("No se puede modificar un hecho creado hace mas de una semana");
        }
        this.hechoRepository.save(hecho);
        return this.hechoOutputDTO(hecho);
    }
    /* AUXILIAR METHODS */
    private HechoOutputDTO hechoOutputDTO(Hecho hecho) {
        HechoOutputDTO dto = new HechoOutputDTO();
        dto.setId(hecho.getId());
        dto.setTitulo(hecho.getTitulo());
        dto.setDescripcion(hecho.getDescripcion());
        dto.setCategoria(hecho.getCategoria().getNombre());
        dto.setLatitud(hecho.getUbicacion().getLatitud());
        dto.setLongitud(hecho.getUbicacion().getLongitud());
        dto.setFechaCreacion(hecho.getFechaCreacion());
        dto.setFechaUltimoCambio(hecho.getFechaModificacion());
        dto.setEstado(hecho.getEstado());
        dto.setIdContribuyente(hecho.getContribuyente() != null ? hecho.getContribuyente().getId() : null);
        if(hecho.getContenidoMultimedia() != null) {
            dto.setContenidoMultimedia(
                    hecho.getContenidoMultimedia().stream()
                            .map(contenido -> {
                        MultimediaDTO contenidoDTO = new MultimediaDTO();
                        contenidoDTO.setId(contenido.getId());
                        contenidoDTO.setTipo(contenido.getTipo());
                        contenidoDTO.setPath(contenido.getPath());
                        contenidoDTO.setNombre(contenido.getNombre());
                        contenidoDTO.setIdHecho(contenido.getId());
                        return contenidoDTO;
                    }).toList()
            );
        }
        return dto;
    }

    private HechoOutputExternalDTO hechoOutputExternalDTO(Hecho hecho){
        HechoOutputExternalDTO dto = new HechoOutputExternalDTO();
        dto.setId(hecho.getId().toString());
        dto.setTitulo(hecho.getTitulo());
        dto.setDescripcion(hecho.getDescripcion());
        dto.setCategoria(hecho.getCategoria().getNombre());
        dto.setLatitud(hecho.getUbicacion().getLatitud());
        dto.setLongitud(hecho.getUbicacion().getLongitud());
        dto.setFechaAcontecimiento(hecho.getFechaAcontecimiento().toString());
        dto.setFechaReporte(hecho.getFechaCreacion().toString());
        dto.setTipoContenidoMultimedia(hecho.getContenidoMultimedia().get(0).getTipo()); //TODO: le paso el 1ro, pero hay q cambiarlo
        dto.setPath(hecho.getContenidoMultimedia().get(0).getPath());
        dto.setTipoDeOrigen("CONTRIBUYENTE");
        dto.setContribuyente(hecho.getContribuyente() != null ? hecho.getContribuyente().getNombre() : "ANONIMO");
        /*
        Por ahora se los seteo en null, pero creo que con la longitud y latitud
        se pueden obtener estos datos con GEOREF
         */
        dto.setProvincia(null);
        dto.setMunicipio(null);
        dto.setCiudad(null);
        return dto;
    }

    private Hecho hechoFromInputDTO(HechoInputDTO hechoInputDTO) {
        Hecho hecho = new Hecho();
        hecho.setTitulo(hechoInputDTO.getTitulo());
        hecho.setDescripcion(hechoInputDTO.getDescripcion());
        hecho.setCategoria(this.categoriaRepository.findByNombre(hechoInputDTO.getCategoria()));
        hecho.getUbicacion().setLatitud(hechoInputDTO.getLatitud());
        hecho.getUbicacion().setLongitud(hechoInputDTO.getLongitud());
        if(hechoInputDTO.getContenidoMultimedia() != null) {
            hecho.setContenidoMultimedia(
                    hechoInputDTO.getContenidoMultimedia().stream()
                            .map(contenidoDTO -> {
                                ContenidoMultimedia contenido = new ContenidoMultimedia();
                                contenido.setId(contenidoDTO.getId());
                                contenido.setTipo(contenidoDTO.getTipo());
                                contenido.setPath(contenidoDTO.getPath());
                                contenido.setNombre(contenidoDTO.getNombre());
                                return contenido;
                            }).toList()
            );
        }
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
        hecho.setCategoria(this.categoriaRepository.findByNombre(comparacionHechoDTO.getCategoria()));
        hecho.getUbicacion().setLatitud(comparacionHechoDTO.getLatitud());
        hecho.getUbicacion().setLongitud(comparacionHechoDTO.getLongitud());
        hecho.setFechaAcontecimiento(LocalDateTime.parse(comparacionHechoDTO.getFechaDeAcontecimiento())); //TODO: ponerse de acuerdo con el formato de fecha
        return hecho;
    }
}
