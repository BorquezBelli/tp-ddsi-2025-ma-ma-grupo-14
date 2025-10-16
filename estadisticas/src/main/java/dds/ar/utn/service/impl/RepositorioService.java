package dds.ar.utn.service.impl;

import dds.ar.utn.models.dtos.input.ColeccionInputDTO;
import dds.ar.utn.models.dtos.input.HechoInputDTO;
import dds.ar.utn.models.dtos.input.SolicitudInputDTO;
import dds.ar.utn.models.entities.*;
import dds.ar.utn.models.repositories.IColeccionRepository;
import dds.ar.utn.models.repositories.IHechoRepository;
import dds.ar.utn.models.repositories.IRespuestaRepository;
import dds.ar.utn.models.repositories.ISolicitudDeEliminacionRepository;
import dds.ar.utn.service.IRepositorioService;
import dds.ar.utn.utils.IAgregadorClient;
import dds.ar.utn.utils.INormalizador;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class RepositorioService implements IRepositorioService {
    private final IAgregadorClient agregadorClient;
    private final INormalizador normalizador;
    private final IHechoRepository hechoRepo;
    private final IColeccionRepository colecccionRepo;
    private final IRespuestaRepository respuestaRepo;
    private final ISolicitudDeEliminacionRepository solicitudRepo;

    public RepositorioService(IAgregadorClient agregadorClient,
                              IHechoRepository hechoRepo,
                              IColeccionRepository coleccionRepo,
                              ISolicitudDeEliminacionRepository solicitudRepository,
                              IRespuestaRepository respuestaRepo,
                              INormalizador normalizador) {
        this.agregadorClient = agregadorClient;
        this.hechoRepo = hechoRepo;
        this.colecccionRepo = coleccionRepo;
        this.solicitudRepo = solicitudRepository;
        this.normalizador = normalizador;
        this.respuestaRepo = respuestaRepo;
    }

    @Override
    @Transactional
    public void actualizarRepositorios() {
        respuestaRepo.deleteAll();
        actualizarRepositorioHechos();
        actualizarRepositorioColecciones();
        actualizarRepositorioSolicitudes();

    }

    @Override
    public void actualizarRepositorioHechos() {

        for (HechoInputDTO dto : agregadorClient.traerHechos()){

            Categoria categoria = Categoria.of(normalizador.normalizar(dto.getCategoria()), dto.getCategoria());
            Provincia provincia = Provincia.of(normalizador.normalizar(dto.getProvincia()), dto.getProvincia());

            Hecho hecho = Hecho.of(
                    dto.getId(),
                    dto.getTitulo(),
                    provincia,
                    categoria,
                    dto.getFecha_acontecimiento(),
                    dto.getEliminado());

            hechoRepo.save(hecho);
        }
    }

    @Override
    public void actualizarRepositorioColecciones() {
        for (ColeccionInputDTO dto : agregadorClient.traerColecciones()){
            Coleccion coleccion = Coleccion.of(dto.getId(),dto.getTitulo(),dto.getEliminada());

            for (HechoInputDTO hechoDTO : dto.getHechos()){
                Categoria categoria = Categoria.of(normalizador.normalizar(hechoDTO.getCategoria()), hechoDTO.getCategoria());
                Provincia provincia = Provincia.of(normalizador.normalizar(hechoDTO.getProvincia()), hechoDTO.getProvincia());

                Hecho hecho = Hecho.of(
                        hechoDTO.getId(),
                        hechoDTO.getTitulo(),
                        provincia,
                        categoria,
                        hechoDTO.getFecha_acontecimiento(),
                        hechoDTO.getEliminado());

                coleccion.getHechos().add(hecho);
            }
            colecccionRepo.save(coleccion);
        }
    }

    @Override
    public void actualizarRepositorioSolicitudes() {
        for (SolicitudInputDTO dto : agregadorClient.traerSolicitudes()){
            SolicitudDeEliminacion solicitud = SolicitudDeEliminacion.of(dto.getId(),dto.getEsSpam());

            solicitudRepo.save(solicitud);
        }
    }

    @Override
    public void eliminarHecho(String idHecho) {
        Hecho hecho = hechoRepo.findById(idHecho).orElse(null);
        if(hecho != null){
          hecho.setEliminado(true);
          hechoRepo.save(hecho);
        }
    }

    @Override
    public void eliminarColeccion(String idColeccion) {
        Coleccion coleccion = colecccionRepo.findById(idColeccion).orElse(null);
        if (coleccion != null){
            coleccion.setEliminada(true);
            colecccionRepo.save(coleccion);
        }
    }
}
