package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.conversores.IConversorHechoADTO;
import dds.ar.utn.proxy.models.dtos.input.HechoAChequearConsensoDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.fuentes.IGestorDeFuentes;
import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import dds.ar.utn.proxy.services.ICategoriaService;
import dds.ar.utn.proxy.services.IHechoService;
import dds.ar.utn.proxy.utils.INormalizador;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class HechoService implements IHechoService {

    private final IHechoRepository hechoRepository;
    private final IGestorDeFuentes gestorFuentes;
    private final ICategoriaService categoriaService;

    @Autowired
    private IConversorHechoADTO conversorHechoADTO;
    @Autowired
    private IConversorDTOAHecho conversorDTOAHecho;

    @Autowired
    private INormalizador normalizador;

    public HechoService(IHechoRepository hechoRepository,
                        IGestorDeFuentes gestorFuentes,
                        ICategoriaService categoriaService) {

        this.hechoRepository = hechoRepository;
        this.gestorFuentes = gestorFuentes;
        this.categoriaService = categoriaService;
    }


    private void actualizarRepo() {
        List<HechoOutputDTO> externos = gestorFuentes.buscarTodosLosHechos();
        long countMeta = externos.stream().filter(e -> "METAMAPA".equals(e.getTipoDeOrigen())).count();
        long countApi  = externos.stream().filter(e -> "API_EXTERNA".equals(e.getTipoDeOrigen())).count();

        List<Hecho> hechosActualizados = this.actualizarHechos(externos);
        hechoRepository.saveAll(hechosActualizados);

    }

    private List<Hecho> actualizarHechos(List<HechoOutputDTO> externos) {
        return externos.stream()
                .map(dto -> {
                    Hecho nuevo = conversorDTOAHecho.convertirDTOAHecho(
                            dto, categoriaService.normalizarCategoria(dto.getCategoria()));

                    String idEnOrigen = nuevo.getIdEnFuente();
                    if (idEnOrigen != null) {
                        hechoRepository.findByidEnFuente(idEnOrigen)
                                .ifPresent(existente -> {
                                    nuevo.setIdSistema(existente.getIdSistema());
                                    nuevo.setEliminado(Boolean.TRUE.equals(existente.getEliminado()));
                                    nuevo.setEnviado(Boolean.TRUE.equals(existente.getEnviado()));
                                });
                    } else {
                        nuevo.setEliminado(false);
                    }
                    return nuevo;
                })
                .toList();
    }



    @Override
    public HechoOutputDTO buscarHecho(String id) {
        Hecho hecho = hechoRepository.findById(id).orElse(null);
        if (hecho != null && hecho.getEliminado().equals(Boolean.FALSE)) {
            return conversorHechoADTO.convertirHechoADTO(hecho);
        }
        return null;
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosHechosDeMetamapa(Filtro filtro) {
        List<HechoOutputDTO> hechosaActualizar= gestorFuentes.buscarTodosLosHechosFiltrando(filtro);

        List<Hecho> hechosActualizados = this.actualizarHechos(hechosaActualizar);

        hechoRepository.saveAll(hechosActualizados);

        return hechosActualizados.stream().map(hecho -> conversorHechoADTO.convertirHechoADTO(hecho)).toList();
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosActualizadosEn(String fecha) {
        List<HechoOutputDTO> hechosaActualizar = gestorFuentes.buscarTodosLosHechosActualizadosEn(fecha);

        List<Hecho> hechosActualizados = this.actualizarHechos(hechosaActualizar);

        hechoRepository.saveAll(hechosActualizados);

        return hechosActualizados.stream().map(hecho -> conversorHechoADTO.convertirHechoADTO(hecho)).toList();
    }

    @Override
    public void eliminar(String id) {
        this.actualizarRepo();
        Hecho hechoAEliminar =  hechoRepository.findById(id).orElse(null);
        if (hechoAEliminar != null) {
            hechoAEliminar.setEliminado(true);
            hechoRepository.save(hechoAEliminar);
        }
    }

    @Override
    public List<HechoOutputDTO> buscarTodosLosActualizables() {
        this.actualizarRepo();
        List<Hecho> hechosApiExterna = hechoRepository.findByOrigenAndEliminadoFalseAndEnviadoFalse("API_EXTERNA");
        List<Hecho> hechosModificados = hechosApiExterna.stream().peek(hecho -> hecho.setEnviado(Boolean.TRUE)).toList();
        hechoRepository.saveAll(hechosModificados);
        return hechosApiExterna.stream().map(hecho -> conversorHechoADTO.convertirHechoADTO(hecho)).toList();
    }


    @Override
    public boolean esConsensuado(HechoAChequearConsensoDTO hechoAChequearConsensoDTO) {
        //this.actualizarRepo(); //Con eso actualizo el REPO a lo mas nuevo de metamapa y API

        Hecho hechoAChequearConsenso = Hecho.of(
                null,
                hechoAChequearConsensoDTO.getTitulo(),
                hechoAChequearConsensoDTO.getDescripcion(),
                categoriaService.normalizarCategoria(hechoAChequearConsensoDTO.getCategoria()),
                hechoAChequearConsensoDTO.getLatitud(),
                hechoAChequearConsensoDTO.getLongitud(),
                null,
                null,
                null,
                normalizador.normalizarFecha(hechoAChequearConsensoDTO.getFechaAcontecimiento()),
                null,
                null,
                null,
                null);

        List<Hecho> hechosIguales = this.hechosIguales(hechoAChequearConsenso);

        return !hechosIguales.isEmpty();
    }

    public List<Hecho> hechosIguales(Hecho hechoAChequearConsenso) {
        List<Hecho> hechos = hechoRepository.findAll();

        return hechos.stream().filter(h->{
            return
                    normalizador.normalizar(h.getTitulo()).equals(normalizador.normalizar(hechoAChequearConsenso.getTitulo()))  &&
                    // normalizador.normalizar(h.getDescripcion()).equals(normalizador.normalizar(hechoAChequearConsenso.getDescripcion())) && //comento para que el consenso no sea tan restrictivo
                    h.getCategoria().getNombre_normalizado().equals(hechoAChequearConsenso.getCategoria().getNombre_normalizado()) &&
                    //(hechoAChequearConsenso.getLatitud()  == null || h.getLatitud().equals(hechoAChequearConsenso.getLatitud())) && //comento para que el consenso no sea tan restrictivo
                    //(hechoAChequearConsenso.getLongitud() == null || h.getLongitud().equals(hechoAChequearConsenso.getLongitud()) && //comento para que el consenso no sea tan restrictivo
                    h.getFechaAcontecimiento().toLocalDate().isEqual(hechoAChequearConsenso.getFechaAcontecimiento().toLocalDate());
        }).toList();
    }


    public List<Hecho> buscarPorTitulo(String titulo) {
        return hechoRepository.findAllByTituloAndEliminadoFalse(titulo);
    }
}
