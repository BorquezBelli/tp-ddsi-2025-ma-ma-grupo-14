package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.IDetectorDeSpam;
import dds.ar.utn.agregador.models.repositories.ISolicitudDeEliminacionRepository;
import dds.ar.utn.agregador.services.ISolicitudDeEliminacionService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SolicitudDeEliminacionService implements ISolicitudDeEliminacionService {

    @Autowired
    private ISolicitudDeEliminacionRepository solicitudDeEliminacionRepository;
    @Autowired
    private IHechoRepository hechoRepository;

    private final IDetectorDeSpam detectorDeSpam;

    public SolicitudDeEliminacionService(IDetectorDeSpam detectorDeSpam) {
        this.detectorDeSpam = detectorDeSpam;
    }

    @Override
    public SolicitudOutputDTO crear(SolicitudInputDTO solicitudInputDTO) {
        if(this.detectorDeSpam.esSpam(solicitudInputDTO.getJustificacion()))
            return null;
        else{
            SolicitudDeEliminacion solicitud = SolicitudDeEliminacion.of(hechoRepository.findById(solicitudInputDTO.getIdHecho()),solicitudInputDTO.getJustificacion(),null);
            solicitudDeEliminacionRepository.save(solicitud);

            SolicitudOutputDTO solicitudOutputDTO = new SolicitudOutputDTO();
            solicitudOutputDTO.setIdSolicitud(solicitud.getId());
            solicitudOutputDTO.setJustificacion(solicitud.getJustificacion());
            solicitudOutputDTO.setIdHecho(solicitud.getHecho().getId());

            return solicitudOutputDTO;
        }
    }

    @Override
    public boolean evaluar(Long id, boolean evaluacion) {
        SolicitudDeEliminacion solicitud = solicitudDeEliminacionRepository.findById(id);
        return evaluacion == solicitud.evaluarSolicitud(evaluacion,null);
        //interpreto que si la evaluacion fue true, y devuelve true, entonces funciono
        //interpreto que si la evaluacion fue false, y devuelve false, entonces funciono
        //si devuelve false cuando fue true entonces no funciono
    }

    @Override
    public SolicitudOutputDTO findById(Long id) {
        return null;
    }
}
