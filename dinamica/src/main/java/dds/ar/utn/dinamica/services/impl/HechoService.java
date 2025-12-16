package dds.ar.utn.dinamica.services.impl;

import dds.ar.utn.dinamica.exceptions.ContribuyenteException;
import dds.ar.utn.dinamica.exceptions.HechoIDInvalidoException;
import dds.ar.utn.dinamica.exceptions.LimiteDiasException;
import dds.ar.utn.dinamica.exceptions.SolicitudIDInvalidaException;
import dds.ar.utn.dinamica.models.dtos.externals.input.ConsensoDTO;
import dds.ar.utn.dinamica.models.dtos.externals.output.HechoOutputExternalDTO;
import dds.ar.utn.dinamica.models.dtos.input.EvaluacionDeSolicitudDTO;
import dds.ar.utn.dinamica.models.dtos.input.HechoInputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.models.dtos.MultimediaDTO;
import dds.ar.utn.dinamica.models.dtos.output.SolicitudListadaOutputDTO;
import dds.ar.utn.dinamica.models.dtos.output.SolicitudOutputDTO;
import dds.ar.utn.dinamica.models.entities.*;
import dds.ar.utn.dinamica.models.repositories.*;
import dds.ar.utn.dinamica.services.IHechoService;
import dds.ar.utn.dinamica.utils.INormalizador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.dao.DataIntegrityViolationException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class HechoService implements IHechoService {

    @Autowired
    private IHechoRepository hechoRepository;
    @Autowired
    private IContribuyenteRepository contribuyenteRepository;
    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IEdicionDeHechoRepository edicionRepository;

    @Autowired
    private INormalizador normalizador;

    @Autowired
    private ISolicitudDeEdicionRepository solicitudDeEdicionRepository;

    @Override
    public List<HechoOutputDTO> findAllAdmin() {
        return this.hechoRepository.findAll()
                .stream()
                .map(this::hechoOutputDTO)
                .toList();
    }

    @Override
    public HechoOutputDTO findByIdAdmin(String id) {
        Hecho hecho = buscarPorIdInterno(id);
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public HechoOutputDTO findHechoByIdForContribuyente(String id) {
        Hecho hecho = buscarPorIdInterno(id);
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public List<HechoOutputExternalDTO> findAllAgregador() {
        return this.hechoRepository.findAll()
                .stream()
                .filter(hecho -> Boolean.TRUE.equals(hecho.getActivo()))
                .map(this::hechoOutputExternalDTO)
                .toList();
    }

    @Override
    public List<HechoOutputExternalDTO> findAllAgregadorModificados() {
        List<Hecho> hechosModificados = this.hechoRepository.findAll()
                .stream()
                .filter(h -> Boolean.TRUE.equals(h.getActivo()))
                .filter(h -> Boolean.TRUE.equals(h.getModificado()))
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
    @Transactional
    public HechoOutputDTO create(HechoInputDTO dto) {
        Hecho hecho = new Hecho();
        this.hechoFromInputDTO(hecho, dto);

        hecho.setFechaModificacion(LocalDateTime.now());
        //Si la persona es anonima o esta registrada, el hecho queda ACEPTADO
        hecho.setEstado(estado.ACEPTADO);

        //El id del contribuyente ya me llega verificado
        hecho.setContribuyenteId((dto.getIdContribuyente()));

        /*
        if (dto.getIdContribuyente() != null) {
            Contribuyente c = contribuyenteRepository.findById(dto.getIdContribuyente())
                    .orElseThrow(() -> new IllegalArgumentException("Contribuyente con ID: " + dto.getIdContribuyente() + " no encontrado"));
            hecho.setContribuyente(c);
        } else {
            // anónimo: no hay contribuyente asociado
            hecho.setContribuyente(null);
        }
        */

        //Seteo de atributos persistentes
        hecho.setFechaCreacion(LocalDate.now());
        hecho.setActivo(true);
        hecho.setModificado(true); //nuevo hecho, se considera modificado para el agregador?
        hecho.setPendienteModificacion(false);

        this.hechoRepository.save(hecho);
        return this.hechoOutputDTO(hecho);
    }

    @Override
    public void softDelete(String id){
        Hecho hecho = buscarPorIdInterno(id);
        hecho.setActivo(false); //marcar como eliminado no se considera una modificación de informacion
        this.hechoRepository.save(hecho);
    }

    @Override
    public void delete(String id) {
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
    @Transactional
    public Void update(Long id, EvaluacionDeSolicitudDTO evaluacionDeSolicitudDTO) {

        SolicitudDeEdicion solicitud = solicitudDeEdicionRepository.findById(id).orElse(null);

        if (solicitud == null)
            throw new SolicitudIDInvalidaException("Id de solicitud inválida al intentar evaluar la solicitud");

        Hecho hecho = solicitud.getHecho();

        if (evaluacionDeSolicitudDTO.getEvaluacion()) {
            solicitud.setEstado(estado.ACEPTADO);

            hecho.setTitulo(solicitud.getEdicion().getTitulo());
            hecho.setDescripcion(solicitud.getEdicion().getDescripcion());
            hecho.setCategoria(solicitud.getEdicion().getCategoria());
            hecho.setUbicacion(solicitud.getEdicion().getUbicacion());
            hecho.setFechaAcontecimiento(solicitud.getEdicion().getFechaAcontecimiento());

            /*
            if (hecho.getContenidoMultimedia() == null) {
                hecho.setContenidoMultimedia(new ArrayList<>());
            } else {
                hecho.getContenidoMultimedia().clear();
            }

            if (solicitud.getEdicion().getContenidoMultimedia() != null) {
                hecho.getContenidoMultimedia().addAll(new ArrayList<>(solicitud.getEdicion().getContenidoMultimedia()));
            }
             */

            hecho.setFechaModificacion(LocalDateTime.now());
            hecho.setModificado(true);
            hecho.setPendienteModificacion(Boolean.FALSE);
            hechoRepository.save(hecho);
        } else {
            solicitud.setEstado(estado.RECHAZADO);
        }


        solicitud.setConsideracionDeAdmin(evaluacionDeSolicitudDTO.getConsideraciones());
        solicitud.setFechaEvaluacion(LocalDateTime.now());
        solicitud.setAdminEvaluador(evaluacionDeSolicitudDTO.getAdmin());
        solicitudDeEdicionRepository.save(solicitud);
        return null;
    }

    @Override
    public Void solicitarEdicion(String id, HechoInputDTO hechoInputDTO) {

        Optional<Hecho> hecho = hechoRepository.findById(id);

        if(hecho.isEmpty())
            throw new HechoIDInvalidoException("No existe este hecho");

        if (hecho.get().getContribuyenteId() == null)
            throw new ContribuyenteException("Un hecho anónimo no puede ser editado");

        if(solicitudDeEdicionRepository.findByHechoId(id) != null)
            throw new HechoIDInvalidoException("Ya existe una solicitud de edicion para este hecho");

        if (hechoInputDTO.getIdContribuyente() == null)
            throw new ContribuyenteException("Contribuyente ANONIMO no puede editar un hecho");


        if (hecho.get().getFechaCreacion().plusDays(diasEdicionHechos).isBefore(LocalDate.now()))
            throw new LimiteDiasException("No se puede modificar un hecho creado hace mas de una semana");

        hecho.get().setPendienteModificacion(Boolean.TRUE);

        EdicionDeHecho edicionDeHecho =this.edicionDeHechoFromInputDTO(hechoInputDTO);

        edicionRepository.save(edicionDeHecho);

        SolicitudDeEdicion solicitudDeEdicion = new SolicitudDeEdicion();

        solicitudDeEdicion.setEdicion(edicionDeHecho);

        solicitudDeEdicion.setEstado(estado.EN_REVISION);

        solicitudDeEdicion.setAdminEvaluador(null);

        solicitudDeEdicion.setFechaCreacion(LocalDateTime.now());

        solicitudDeEdicion.setFechaEvaluacion(LocalDateTime.now());

        solicitudDeEdicion.setConsideracionDeAdmin(null);

        solicitudDeEdicion.setHecho(hecho.get());

        solicitudDeEdicionRepository.save(solicitudDeEdicion);

        return null;
    }

    @Override
    public List<SolicitudListadaOutputDTO> findAllSolicitudesEdicion() {
        return solicitudDeEdicionRepository.findAll().stream()
                .map(this::solicitudListadaOutputDTO)
                .toList();
    }

    public Boolean estaConsensuado(ConsensoDTO consensoDTO) {

        Hecho hechoAEvaluar = hechoFromConsensoDTO(consensoDTO);

        List<Hecho> hechosSimilares = this.hechoRepository.findAll()
                .stream()
                .filter(h -> Boolean.TRUE.equals(h.getActivo()))
                .filter(h -> normalizador.normalizar(h.getTitulo()).equals(normalizador.normalizar(hechoAEvaluar.getTitulo())))
                //.filter(h -> normalizador.normalizar(h.getDescripcion()).equals(normalizador.normalizar(hechoAEvaluar.getDescripcion()))) // comento para que sea menos restrictivo
                .filter(h->normalizador.normalizar(h.getCategoria().getNombre()).equals(normalizador.normalizar(hechoAEvaluar.getCategoria().getNombre())))
                .filter(h->  (hechoAEvaluar.getUbicacion().getProvincia() == null) || (hechoAEvaluar.getUbicacion().getProvincia().isEmpty()) || normalizador.normalizar(h.getUbicacion().getProvincia()).equals(normalizador.normalizar(hechoAEvaluar.getUbicacion().getProvincia())))
                .filter(h->  (hechoAEvaluar.getUbicacion().getMunicipio() == null) || (hechoAEvaluar.getUbicacion().getMunicipio().isEmpty()) || normalizador.normalizar(h.getUbicacion().getMunicipio()).equals(normalizador.normalizar(hechoAEvaluar.getUbicacion().getMunicipio())))
                .filter(h->  (hechoAEvaluar.getUbicacion().getCiudad() == null)    || (hechoAEvaluar.getUbicacion().getCiudad().isEmpty())    || normalizador.normalizar(h.getUbicacion().getCiudad()).equals(normalizador.normalizar(hechoAEvaluar.getUbicacion().getCiudad())))
                .filter(h -> h.getFechaAcontecimiento().toLocalDate().isEqual(hechoAEvaluar.getFechaAcontecimiento().toLocalDate()))
                .toList();

        return !hechosSimilares.isEmpty();
    }

    public List<HechoOutputDTO> findAllByContribuyenteId(Long contribuyenteId) {
        return this.hechoRepository.findAllByContribuyenteIdAndActivoEquals(contribuyenteId,Boolean.TRUE)
                .stream()
                .map(this::hechoOutputDTO)
                .toList();
    }

    @Override
    public SolicitudOutputDTO findSolicitud(Long id) {

        SolicitudDeEdicion solicitudDeEdicion = solicitudDeEdicionRepository.findById(id).orElse(null);

        if(solicitudDeEdicion == null)
            throw new HechoIDInvalidoException("No existe este hecho");

        return this.solicitudOutputDTO(solicitudDeEdicion);
    }

    /* AUXILIAR METHODS */

    private HechoOutputDTO hechoOutputDTO(Hecho hecho) {
        HechoOutputDTO dto = new HechoOutputDTO();
        dto.setId(hecho.getId());
        dto.setTitulo(hecho.getTitulo());
        dto.setDescripcion(hecho.getDescripcion());
        dto.setCategoria(hecho.getCategoria().getNombre());

        dto.setFechaReporte(hecho.getFechaCreacion().toString());
        dto.setFechaUltimoCambio(hecho.getFechaModificacion().toString());
        dto.setFechaAcontecimiento(hecho.getFechaAcontecimiento().toString());

        dto.setEstado(hecho.getEstado());

        dto.setLatitud(hecho.getUbicacion().getLatitud());
        dto.setLongitud(hecho.getUbicacion().getLongitud());
        dto.setProvincia(hecho.getUbicacion().getProvincia());
        dto.setMunicipio(hecho.getUbicacion().getMunicipio());
        dto.setCiudad(hecho.getUbicacion().getCiudad());

        dto.setIdContribuyente(hecho.getContribuyenteId() != null ? hecho.getContribuyenteId() : null);
        if(hecho.getContenidoMultimedia() != null) {
            dto.setContenidoMultimedia(
                    hecho.getContenidoMultimedia().stream()
                            .peek(c -> System.out.println("ENTRA STREAM -> multimedia id=" + c.getId()))
                            .map(contenido -> {
                                MultimediaDTO contenidoDTO = new MultimediaDTO();
                                contenidoDTO.setId(contenido.getId());
                                contenidoDTO.setTipo(contenido.getTipo());
                                contenidoDTO.setPath(contenido.getPath());
                                contenidoDTO.setNombre(contenido.getNombre());
                                return contenidoDTO;
                            })
                            .toList()
            );

        }
        dto.setEsModificable(
                hecho.getFechaCreacion()
                        .plusDays(diasEdicionHechos)
                        .isAfter(LocalDate.now()) &&
                        !hecho.getPendienteModificacion() &&
                        hecho.getActivo()
        );
        dto.setActivo(hecho.getActivo());
        return dto;
    }

    private SolicitudListadaOutputDTO solicitudListadaOutputDTO(SolicitudDeEdicion solicitudDeEdicion) {
        SolicitudListadaOutputDTO dto = new SolicitudListadaOutputDTO();
        dto.setId(solicitudDeEdicion.getId());
        dto.setHechoId(solicitudDeEdicion.getHecho().getId());
        dto.setAdminEvaluador(solicitudDeEdicion.getAdminEvaluador());
        dto.setTitulo(solicitudDeEdicion.getEdicion().getTitulo());
        dto.setEstado(solicitudDeEdicion.getEstado().toString());
        return dto;
    }

    private SolicitudOutputDTO solicitudOutputDTO(SolicitudDeEdicion solicitudDeEdicion) {

        SolicitudOutputDTO dto = new SolicitudOutputDTO();
        dto.setId(solicitudDeEdicion.getId());
        dto.setHechoId(solicitudDeEdicion.getHecho().getId());

        dto.setTitulo(solicitudDeEdicion.getEdicion().getTitulo());
        dto.setDescripcion(solicitudDeEdicion.getEdicion().getDescripcion());
        dto.setCategoria(solicitudDeEdicion.getEdicion().getCategoria().getNombre());
        dto.setLatitud(solicitudDeEdicion.getEdicion().getUbicacion().getLatitud());
        dto.setLongitud(solicitudDeEdicion.getEdicion().getUbicacion().getLongitud());
        dto.setProvincia(solicitudDeEdicion.getEdicion().getUbicacion().getProvincia());
        dto.setMunicipio(solicitudDeEdicion.getEdicion().getUbicacion().getMunicipio());
        dto.setCiudad(solicitudDeEdicion.getEdicion().getUbicacion().getCiudad());
        dto.setFechaAcontecimiento(solicitudDeEdicion.getEdicion().getFechaAcontecimiento().toString());
        /*
        if(solicitudDeEdicion.getEdicion().getContenidoMultimedia() != null) {
            dto.setContenidoMultimedia(
                    solicitudDeEdicion.getEdicion().getContenidoMultimedia().stream()
                            .map(contenido -> {
                                MultimediaDTO contenidoDTO = new MultimediaDTO();
                                contenidoDTO.setId(contenido.getId());
                                contenidoDTO.setTipo(contenido.getTipo());
                                contenidoDTO.setPath(contenido.getPath());
                                contenidoDTO.setNombre(contenido.getNombre());
                                return contenidoDTO;
                            }).toList()
            );
        }
         */

        dto.setEstado(solicitudDeEdicion.getEstado().toString());

        dto.setAdminEvaluador(solicitudDeEdicion.getAdminEvaluador());
        dto.setFechaCreacion(solicitudDeEdicion.getFechaCreacion().toString());
        dto.setFechaModificacion(solicitudDeEdicion.getFechaEvaluacion().toString());
        dto.setConsideracionDeAdmin(solicitudDeEdicion.getConsideracionDeAdmin());

        return dto;
    }

    private HechoOutputExternalDTO hechoOutputExternalDTO(Hecho hecho){
        HechoOutputExternalDTO dto = new HechoOutputExternalDTO();

        dto.setId(hecho.getId());
        dto.setTitulo(hecho.getTitulo());
        dto.setDescripcion(hecho.getDescripcion());
        dto.setCategoria(hecho.getCategoria().getNombre());

        dto.setLatitud(hecho.getUbicacion().getLatitud());
        dto.setLongitud(hecho.getUbicacion().getLongitud());
        dto.setProvincia(hecho.getUbicacion().getProvincia());
        dto.setMunicipio(hecho.getUbicacion().getMunicipio());
        dto.setCiudad(hecho.getUbicacion().getCiudad());

        dto.setFechaAcontecimiento(hecho.getFechaAcontecimiento().toString());
        dto.setFechaReporte(hecho.getFechaCreacion().toString());

        if (hecho.getContenidoMultimedia() != null && !hecho.getContenidoMultimedia().isEmpty()) {
            dto.setContenidoMultimediaDTOExternalList(
                hecho.getContenidoMultimedia().stream().map(contenido -> {;
                MultimediaDTO contenidoDTO = new MultimediaDTO();
                contenidoDTO.setId(contenido.getId());
                contenidoDTO.setTipo(contenido.getTipo());
                contenidoDTO.setPath(contenido.getPath());
                contenidoDTO.setNombre(contenido.getNombre());
                return contenidoDTO;
            }).toList()
            );
        } else {
            dto.setContenidoMultimediaDTOExternalList(java.util.List.of());
        }

        dto.setTipoDeOrigen("CONTRIBUYENTE");
        dto.setContribuyente(hecho.getContribuyenteId() != null ? hecho.getContribuyenteId() : null);

        return dto;
    }

    private Hecho hechoFromInputDTO(Hecho hecho, HechoInputDTO hechoInputDTO) {

        hecho.setTitulo(hechoInputDTO.getTitulo());
        hecho.setDescripcion(hechoInputDTO.getDescripcion());

        Categoria categoria = this.categoriaRepository.findByNombre(hechoInputDTO.getCategoria());
        if (categoria == null) {
            Categoria nuevaCategoria = new Categoria();
            nuevaCategoria.setNombre(hechoInputDTO.getCategoria());
            try {
                categoria = categoriaRepository.save(nuevaCategoria);
            } catch (DataIntegrityViolationException ex) {
                // Posible condicion de carrera (increible!) otra transacción inserto la categoría; reintentar fetch
                categoria = this.categoriaRepository.findByNombre(hechoInputDTO.getCategoria());
            }
        }
        hecho.setCategoria(categoria);

        Ubicacion ubicacion = new Ubicacion();
        ubicacion.setLatitud(hechoInputDTO.getLatitud());
        ubicacion.setLongitud(hechoInputDTO.getLongitud());
        ubicacion.setProvincia(hechoInputDTO.getProvincia());
        ubicacion.setMunicipio(hechoInputDTO.getMunicipio());
        ubicacion.setCiudad(hechoInputDTO.getCiudad());
        hecho.setUbicacion(ubicacion);

        hecho.getContenidoMultimedia().clear();
        if (hechoInputDTO.getMultimedia() != null) {
            hechoInputDTO.getMultimedia().forEach(md -> {
                ContenidoMultimedia cm = new ContenidoMultimedia();
                cm.setId(md.getId());
                cm.setTipo(md.getTipo());
                cm.setPath(md.getPath());
                cm.setNombre(md.getNombre());
                cm.setHecho(hecho); // back-reference: para el lado dueño
                hecho.getContenidoMultimedia().add(cm);
            });
        }

        hecho.setFechaAcontecimiento(hechoInputDTO.getFechaAcontecimiento());

        return hecho;
    }


    private EdicionDeHecho edicionDeHechoFromInputDTO(HechoInputDTO hechoInputDTO) {

        EdicionDeHecho edicionDeHecho = new EdicionDeHecho();

        edicionDeHecho.setTitulo(hechoInputDTO.getTitulo());
        edicionDeHecho.setDescripcion(hechoInputDTO.getDescripcion());

        Categoria categoria = this.categoriaRepository.findByNombre(hechoInputDTO.getCategoria());
        if (categoria == null) {
            Categoria nuevaCategoria = new Categoria();
            nuevaCategoria.setNombre(hechoInputDTO.getCategoria());
            try {
                categoria = categoriaRepository.save(nuevaCategoria);
            } catch (DataIntegrityViolationException ex) {
                // Posible condicion de carrera (increible!) otra transacción inserto la categoría; reintentar fetch
                categoria = this.categoriaRepository.findByNombre(hechoInputDTO.getCategoria());
            }
        }
        edicionDeHecho.setCategoria(categoria);

        Ubicacion ubicacion = new Ubicacion();
        ubicacion.setLatitud(hechoInputDTO.getLatitud());
        ubicacion.setLongitud(hechoInputDTO.getLongitud());
        ubicacion.setProvincia(hechoInputDTO.getProvincia());
        ubicacion.setMunicipio(hechoInputDTO.getMunicipio());
        ubicacion.setCiudad(hechoInputDTO.getCiudad());
        edicionDeHecho.setUbicacion(ubicacion);

        /*
        edicionDeHecho.getContenidoMultimedia().clear();
        if (hechoInputDTO.getMultimedia() != null) {
            hechoInputDTO.getMultimedia().forEach(md -> {
                ContenidoMultimedia cm = new ContenidoMultimedia();
                cm.setId(md.getId());
                cm.setTipo(md.getTipo());
                cm.setPath(md.getPath());
                cm.setNombre(md.getNombre());
                cm.setEdicionDeHecho(edicionDeHecho); // back-reference: para el lado dueño
                edicionDeHecho.getContenidoMultimedia().add(cm);
            });
        }
         */

        edicionDeHecho.setFechaAcontecimiento(hechoInputDTO.getFechaAcontecimiento());

        return edicionDeHecho;
    }

    private Hecho buscarPorIdInterno(String id) {
        if (id == null) {
            throw new HechoIDInvalidoException("El ID enviado es null");
        }
        return this.hechoRepository.findById(id)
                .orElseThrow(() -> new HechoIDInvalidoException("Hecho con ID: " + id + " no encontrado"));
    }

    private Hecho hechoFromConsensoDTO(ConsensoDTO consensoDTO) {

        Hecho hecho = new Hecho();

        hecho.setTitulo(consensoDTO.getTitulo());

        hecho.setDescripcion(consensoDTO.getDescripcion());

        Categoria categoria = this.categoriaRepository.findByNombre(consensoDTO.getCategoria());
        if (categoria == null) {
            Categoria nuevaCategoria = new Categoria();
            nuevaCategoria.setNombre(consensoDTO.getCategoria());
            try {
                categoria = categoriaRepository.save(nuevaCategoria);
            } catch (DataIntegrityViolationException ex) {
                // Posible condicion de carrera (increible!) otra transacción inserto la categoría; reintentar fetch
                categoria = this.categoriaRepository.findByNombre(consensoDTO.getCategoria());
            }
        }
        hecho.setCategoria(categoria);

        Ubicacion ubicacion = new Ubicacion();
        ubicacion.setLatitud(consensoDTO.getLatitud());
        ubicacion.setLongitud(consensoDTO.getLongitud());
        ubicacion.setProvincia(consensoDTO.getProvincia());
        ubicacion.setMunicipio(consensoDTO.getMunicipio());
        ubicacion.setCiudad(consensoDTO.getCiudad());

        hecho.setUbicacion(ubicacion);

        hecho.setFechaAcontecimiento(normalizador.normalizarFecha(consensoDTO.getFechaAcontecimiento()));

        return hecho;
    }
}
