package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import dds.ar.utn.agregador.models.exceptions.SolicitudInvalidaException;
import dds.ar.utn.agregador.services.IHechoServiceForSolicitudService;
import dds.ar.utn.agregador.services.utils.IDetectorDeSpam;
import dds.ar.utn.agregador.models.repositories.ISolicitudDeEliminacionRepository;
import dds.ar.utn.agregador.services.ISolicitudDeEliminacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SolicitudDeEliminacionService implements ISolicitudDeEliminacionService {

    @Autowired
    private ISolicitudDeEliminacionRepository solicitudDeEliminacionRepository;

    @Autowired
    private IHechoServiceForSolicitudService hechoServiceForSolicitudService;

    private final IDetectorDeSpam detectorDeSpam;

    public SolicitudDeEliminacionService(IDetectorDeSpam detectorDeSpam) {
        this.detectorDeSpam = detectorDeSpam;
    }

    @Override
    public SolicitudOutputDTO crear(SolicitudInputDTO solicitudInputDTO) {

        String idHecho = solicitudInputDTO.getIdAlfanumerico();
        if(this.detectorDeSpam.esSpam(solicitudInputDTO.getJustificacion()))
            throw new SolicitudInvalidaException("La solicitud es spam.");
        if(solicitudInputDTO.getJustificacion().length()<500)
            throw new SolicitudInvalidaException("La justificacion no es valida.");

        try{
            Hecho hecho= hechoServiceForSolicitudService.buscarHechoPorId(idHecho);
            SolicitudDeEliminacion solicitudDeEliminacion = SolicitudDeEliminacion.of(idHecho,solicitudInputDTO.getJustificacion());
            solicitudDeEliminacionRepository.save(solicitudDeEliminacion);
            return solicitudOutputDTO(solicitudDeEliminacion);
        }catch(HechoInvalidoException e ){
            throw new SolicitudInvalidaException("No existe este hecho");
        }
    }

    @Override
    public void evaluar(Long id, boolean evaluacion,String nombreEvaluador) {
        SolicitudDeEliminacion solicitud = solicitudDeEliminacionRepository.findById(id);
        if(solicitud.evaluarSolicitud(evaluacion,nombreEvaluador)){ //aca evaluamos, si fue aceptada, debemos hacer save del estado del hecho en el repo
            hechoServiceForSolicitudService.marcarEliminadoPorId(solicitud.getIdDeHecho()); //le pedimos al service que haga deleteById(idHecho)
        }
    }

    @Override
    public SolicitudOutputDTO findById(Long id) {
        SolicitudDeEliminacion solicitud = solicitudDeEliminacionRepository.findById(id);
        return SolicitudOutputDTO.of(solicitud, obtenerHechoDeSolicitud(solicitud));
    }

    @Override
    public List<SolicitudOutputDTO> findAll() {
        List<SolicitudDeEliminacion> solicitudes = solicitudDeEliminacionRepository.findAll();
        return solicitudes.stream().map(s-> SolicitudOutputDTO.of(s, obtenerHechoDeSolicitud(s))).toList();
    }

    public Hecho obtenerHechoDeSolicitud(SolicitudDeEliminacion solicitud){
        return hechoServiceForSolicitudService.buscarHechoPorId(solicitud.getIdDeHecho());
    }

    private SolicitudOutputDTO solicitudOutputDTO (SolicitudDeEliminacion solicitudDeEliminacion){
        return SolicitudOutputDTO.of(solicitudDeEliminacion);
    }
}
