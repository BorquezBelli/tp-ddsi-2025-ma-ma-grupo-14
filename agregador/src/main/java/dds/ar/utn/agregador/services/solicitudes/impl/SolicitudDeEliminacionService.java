package dds.ar.utn.agregador.services.solicitudes.impl;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import dds.ar.utn.agregador.models.exceptions.SolicitudInvalidaException;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForSolicitudService;
import dds.ar.utn.agregador.services.solicitudes.ISolicitudDeEliminacionService;
import dds.ar.utn.agregador.utils.IDetectorDeSpam;
import dds.ar.utn.agregador.models.repositories.ISolicitudDeEliminacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SolicitudDeEliminacionService implements ISolicitudDeEliminacionService {

    private Integer LIMITE_VALIDEZ = 500;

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

        String idHecho = solicitudInputDTO.getIdDeHecho();

        if(this.detectorDeSpam.esSpam(solicitudInputDTO.getJustificacion()))
            throw new SolicitudInvalidaException("La solicitud es spam.");

        if(solicitudInputDTO.getJustificacion().length() < LIMITE_VALIDEZ)
            throw new SolicitudInvalidaException("La justificacion no es valida.");

        if(hechoServiceForSolicitudService.existeHecho(idHecho)){
            SolicitudDeEliminacion solicitudDeEliminacion = SolicitudDeEliminacion.of(idHecho,solicitudInputDTO.getJustificacion());
            solicitudDeEliminacionRepository.save(solicitudDeEliminacion);
            return solicitudOutputDTO(solicitudDeEliminacion);
        }else{
            throw new SolicitudInvalidaException("No existe este hecho");
        }
    }

    @Override
    public void evaluar(Long id, boolean evaluacion,String nombreEvaluador) {
        SolicitudDeEliminacion solicitud = solicitudDeEliminacionRepository.findById(id);
        if(solicitud.evaluarSolicitud(evaluacion,nombreEvaluador)){ //aca evaluamos, si fue aceptada, debemos hacer save del estado del hecho en el repo
            hechoServiceForSolicitudService.marcarEliminadoPorId(solicitud.getIdDeHecho()); //le pedimos al service que haga deleteById(idHecho)
        }
        solicitudDeEliminacionRepository.save(solicitud);
    }

    @Override
    public SolicitudOutputDTO findById(Long id) {
        SolicitudDeEliminacion solicitud = solicitudDeEliminacionRepository.findById(id);
        return SolicitudOutputDTO.of(solicitud);
    }

    @Override
    public List<SolicitudOutputDTO> findAll() {
        List<SolicitudDeEliminacion> solicitudes = solicitudDeEliminacionRepository.findAll();
        return solicitudes.stream().map(SolicitudOutputDTO::of).toList();
    }

    private SolicitudOutputDTO solicitudOutputDTO (SolicitudDeEliminacion solicitudDeEliminacion){
        return SolicitudOutputDTO.of(solicitudDeEliminacion);
    }

}
