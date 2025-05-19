package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import dds.ar.utn.agregador.models.entities.solicitudes.HechoInvalidoException;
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
            Hecho hecho = hechoRepository.findById(solicitudInputDTO.getIdHecho());

            if(hecho == null){
                throw new HechoInvalidoException("El hecho con id " + solicitudInputDTO.getIdHecho() + "no existe dentro del repositorio de hechos.");
            }
            if(hecho.getOrigen()!= Origen.FuenteDinamica){
                throw new HechoInvalidoException("El hecho con id " + solicitudInputDTO.getIdHecho() + "no tiene un origen dinamico");
            }

            SolicitudDeEliminacion solicitud = SolicitudDeEliminacion.of(hecho,solicitudInputDTO.getJustificacion(),null);
            solicitudDeEliminacionRepository.save(solicitud);

            SolicitudOutputDTO solicitudOutputDTO = new SolicitudOutputDTO();
            solicitudOutputDTO.setIdSolicitud(solicitud.getId());
            solicitudOutputDTO.setJustificacion(solicitud.getJustificacion());
            solicitudOutputDTO.setIdHecho(hecho.getId());

            return solicitudOutputDTO;
        }
    }

    @Override
    public void evaluar(Long id, boolean evaluacion) {
        SolicitudDeEliminacion solicitud = solicitudDeEliminacionRepository.findById(id);
        solicitud.evaluarSolicitud(evaluacion,null);
    }

    @Override
    public SolicitudOutputDTO findById(Long id) {
        return null;
    }
}
