package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.IDTransformer;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import dds.ar.utn.agregador.models.exceptions.SolicitudInvalidaException;
import dds.ar.utn.agregador.services.IHechoForSolicitudService;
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
    private IHechoForSolicitudService hechoForSolicitudService;

    private final IDetectorDeSpam detectorDeSpam;

    public SolicitudDeEliminacionService(IDetectorDeSpam detectorDeSpam) {
        this.detectorDeSpam = detectorDeSpam;
    }

    @Override
    public SolicitudOutputDTO crear(SolicitudInputDTO solicitudInputDTO) {
        String idToDelete = solicitudInputDTO.getIdAlfanumerico();
        IdHecho idHechoToDelete = IDTransformer.transformID(idToDelete);
        if(this.detectorDeSpam.esSpam(solicitudInputDTO.getJustificacion()))
            throw new SolicitudInvalidaException("La justificacion es spam");
        if(solicitudInputDTO.getJustificacion().length()<500)
            throw new SolicitudInvalidaException("La justificacion no supera los 500 caracteres");

        if(IDTransformer.transformID(idToDelete).getOrigen() == null){
            try{
                Hecho hecho= hechoForSolicitudService.buscarHechoPorIdHecho(idHechoToDelete);
                SolicitudDeEliminacion solicitudDeEliminacion = SolicitudDeEliminacion.of(hecho.getIdHecho(),solicitudInputDTO.getJustificacion());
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
            hechoForSolicitudService.marcarEliminadoPorIdHecho(solicitud.getIdHecho()); //le pedimos al service que haga deleteById(idHecho)
        }

    }

    @Override
    public SolicitudOutputDTO findById(Long id) {
        return solicitudOutputDTO(solicitudDeEliminacionRepository.findById(id));
    }

    private SolicitudOutputDTO solicitudOutputDTO (SolicitudDeEliminacion solicitudDeEliminacion){
        return SolicitudOutputDTO.of(solicitudDeEliminacion);
    }
}
