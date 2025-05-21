package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.IDTransformer;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import dds.ar.utn.agregador.models.exceptions.SolicitudInvalidaException;
import dds.ar.utn.agregador.services.IHechoService;
import dds.ar.utn.agregador.services.utils.IDetectorDeSpam;
import dds.ar.utn.agregador.models.repositories.ISolicitudDeEliminacionRepository;
import dds.ar.utn.agregador.services.ISolicitudDeEliminacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SolicitudDeEliminacionService implements ISolicitudDeEliminacionService {

    @Autowired
    private ISolicitudDeEliminacionRepository solicitudDeEliminacionRepository;

    @Autowired
    private IHechoService hechoService;

    private final IDetectorDeSpam detectorDeSpam;

    public SolicitudDeEliminacionService(IDetectorDeSpam detectorDeSpam) {
        this.detectorDeSpam = detectorDeSpam;
    }

    @Override
    public SolicitudOutputDTO crear(SolicitudInputDTO solicitudInputDTO) {
        String idToDelete = solicitudInputDTO.getIdAlfanumerico();
        if(this.detectorDeSpam.esSpam(solicitudInputDTO.getJustificacion()))
            throw new SolicitudInvalidaException("La justificacion es spam");
        if(solicitudInputDTO.getJustificacion().length()<500)
            throw new SolicitudInvalidaException("La justificacion no supera los 500 caracteres");

        if(IDTransformer.transformID(idToDelete).getOrigen() == null){
            try{
                HechoOutputDTO hechoOutputDTO = hechoService.findHechoDTOByIdAlfanumerico(idToDelete);
                SolicitudDeEliminacion solicitudDeEliminacion = SolicitudDeEliminacion.of(IDTransformer.transformID(hechoOutputDTO.getIdAlfanumerico()),solicitudInputDTO.getJustificacion());
                solicitudDeEliminacionRepository.save(solicitudDeEliminacion);
                return solicitudOutputDTO(solicitudDeEliminacion);
            }catch(HechoInvalidoException e ){
                throw new SolicitudInvalidaException("No existe este hecho");
            }
        }else{
            throw new HechoInvalidoException("El hecho es de tipo desconocido");
        }


    }

    @Override
    public void evaluar(Long id, boolean evaluacion,String nombreEvaluador) {
        SolicitudDeEliminacion solicitud = solicitudDeEliminacionRepository.findById(id);
        if(solicitud.evaluarSolicitud(evaluacion,nombreEvaluador)){ //aca evaluamos, si fue aceptada, debemos hacer save del estado del hecho en el repo
            hechoService.deleteById(IDTransformer.transformID(solicitud.getIdHecho())); //le pedimos al service que haga deleteById(idHecho)
        }

    }

    @Override
    public SolicitudOutputDTO findById(Long id) {
        return solicitudOutputDTO(solicitudDeEliminacionRepository.findById(id));
    }

    private SolicitudOutputDTO solicitudOutputDTO (SolicitudDeEliminacion solicitudDeEliminacion){
        SolicitudOutputDTO solicitudOutputDTO = new SolicitudOutputDTO();
        solicitudOutputDTO.setIdSolicitud(solicitudDeEliminacion.getId());
        solicitudOutputDTO.setJustificacion(solicitudDeEliminacion.getJustificacion());
        solicitudOutputDTO.setIdAlfanumerico(IDTransformer.transformID(solicitudDeEliminacion.getIdHecho()));
        return solicitudOutputDTO;
    }
}
