package dds.ar.utn.agregador.services.solicitudes.impl;

import dds.ar.utn.agregador.models.dto.externals.outputs.SolicitudEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarSolicitudOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.solicitudes.EstadoDeSolicitud;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import dds.ar.utn.agregador.models.exceptions.FuenteNoExisteException;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import dds.ar.utn.agregador.models.exceptions.SolicitudInvalidaException;
import dds.ar.utn.agregador.models.repositories.IFuenteRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.solicitudes.ISolicitudDeEliminacionService;
import dds.ar.utn.agregador.services.solicitudes.ISolicitudDeEliminacionServiceForEstadisticasController;
import dds.ar.utn.agregador.utils.IDetectorDeSpam;
import dds.ar.utn.agregador.models.repositories.ISolicitudDeEliminacionRepository;
import dds.ar.utn.agregador.utils.INormalizador;
import dds.ar.utn.agregador.utils.IServicioEstadisticas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SolicitudDeEliminacionService implements ISolicitudDeEliminacionService, ISolicitudDeEliminacionServiceForEstadisticasController {

    private final Integer LIMITE_VALIDEZ = 500;

    @Autowired
    private ISolicitudDeEliminacionRepository solicitudDeEliminacionRepository;

    @Autowired
    private IFuenteRepository fuenteRepository;

    @Autowired
    private IHechoRepository hechoRepository;

    @Autowired
    private INormalizador normalizador;

    @Autowired
    private IServicioEstadisticas servicioEstadisticas;

    private final IDetectorDeSpam detectorDeSpam;

    public SolicitudDeEliminacionService(IDetectorDeSpam detectorDeSpam) {
        this.detectorDeSpam = detectorDeSpam;
    }

    @Override
    public Void crear(SolicitudInputDTO solicitudInputDTO) {

        String idHecho = solicitudInputDTO.getIdDeHecho();
        Long idFuenteProxy = solicitudInputDTO.getIdFuenteProxy();
        System.out.println(
                "Largo de la justificación recibida: " +
                        (solicitudInputDTO.getJustificacion() != null
                                ? solicitudInputDTO.getJustificacion().length()
                                : "NULL")
        );

        SolicitudDeEliminacion solicitudDeEliminacion = SolicitudDeEliminacion.of(
                idHecho,
                solicitudInputDTO.getJustificacion()
        );

        if(solicitudInputDTO.getJustificacion().length() < LIMITE_VALIDEZ){
            solicitudDeEliminacion.setEsSpam(false);
            solicitudDeEliminacion.evaluarSolicitud(Boolean.FALSE,"Rechazada automáticamente: debe superar los 500 caracteres");
        }else if(this.detectorDeSpam.esSpam(solicitudInputDTO.getJustificacion())) {
            solicitudDeEliminacion.setEsSpam(true);
            solicitudDeEliminacion.evaluarSolicitud(Boolean.FALSE,"Rechazada automáticamente: Spam detectado");
        }else{
            solicitudDeEliminacion.setEsSpam(false);
        }

        if(idFuenteProxy != null){
            Fuente fuente = fuenteRepository.findFuenteById(idFuenteProxy);
            if(fuente == null)
                throw new FuenteNoExisteException(String.format("La fuente de id %d no existe", idFuenteProxy));
            if(fuente.getTipo() != TipoDeFuente.PROXY)
                throw new RuntimeException(String.format("La fuente es de tipo %s, debe ser Proxy", fuente.getTipo().toString()));
            solicitudDeEliminacion.setFuenteProxy(fuente);
            if(fuente.pedirHechoMetamapa(idHecho,normalizador) == null)
                throw new HechoInvalidoException(String.format("No existe el hecho %s en la fuente proxy %d", idHecho,fuente.getId()));
        }else{
            solicitudDeEliminacion.setFuenteProxy(null);
            if (hechoRepository.findHechoById(idHecho) == null)
                throw new HechoInvalidoException(String.format("No existe el hecho %s ",idHecho));
        }

        solicitudDeEliminacionRepository.save(solicitudDeEliminacion);

        return null;

    }

    @Override
    public Void evaluar(Long id, Boolean evaluacion,String nombreEvaluador) {

        SolicitudDeEliminacion solicitud = solicitudDeEliminacionRepository.findSolicitudDeEliminacionById(id);

        if(solicitud == null){
            throw new SolicitudInvalidaException(String.format("No existe la solicitud %d", id));
        }

        Hecho hecho=null;

        if(solicitud.evaluarSolicitud(evaluacion,nombreEvaluador)){ //aca evaluamos, si fue aceptada, debemos hacer save del estado del hecho en el repo
            hecho = hechoRepository.findHechoById(solicitud.getIdDeHecho());
            if(hecho != null){
                hecho.setEliminado(Boolean.TRUE);
                hechoRepository.save(hecho);
                hecho.getFuente().eliminarHecho(solicitud.getIdDeHecho());
            }else{
                solicitud.getFuenteProxy().eliminarHecho(solicitud.getIdDeHecho());
            }

            servicioEstadisticas.informarEliminacionDeHecho(solicitud.getIdDeHecho());
        }

        solicitudDeEliminacionRepository.save(solicitud);

        return null;
    }

    @Override
    public SolicitudOutputDTO findById(Long id) {
        SolicitudDeEliminacion solicitud = solicitudDeEliminacionRepository.findSolicitudDeEliminacionById(id);
        return SolicitudOutputDTO.of(solicitud);
    }

    @Override
    public List<MostrarSolicitudOutputDTO> findAll() {
        List<SolicitudDeEliminacion> solicitudes = solicitudDeEliminacionRepository.findAll();
        return solicitudes.stream().map(MostrarSolicitudOutputDTO::of).toList();
    }


    @Override
    public List<SolicitudEstadisticasDTO> informarSolicitudesDeEliminacion(String fechaLimiteActualizacion) {

        LocalDateTime fecha = normalizador.normalizarFecha(fechaLimiteActualizacion);

        List<SolicitudDeEliminacion> solicitudes = solicitudDeEliminacionRepository.findByFechaYHoraDeCreacionAfter(fecha);

        return solicitudes.stream().map(SolicitudEstadisticasDTO::of).toList();
    }

}
