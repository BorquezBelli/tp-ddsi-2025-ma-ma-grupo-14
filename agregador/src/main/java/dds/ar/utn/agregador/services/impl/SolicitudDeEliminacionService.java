package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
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
    private IHechoRepository hechoRepository;

    private final IDetectorDeSpam detectorDeSpam;

    public SolicitudDeEliminacionService(IDetectorDeSpam detectorDeSpam) {
        this.detectorDeSpam = detectorDeSpam;
    }

    @Override
    public SolicitudOutputDTO crear(SolicitudInputDTO solicitudInputDTO) {
        if(this.detectorDeSpam.esSpam(solicitudInputDTO.getJustificacion()))
            return null;//todo devolver excepcion
        //todo devolver excepcion si no supera minimo 500 caracteres
        else{

            if( solicitudInputDTO.getIdHecho().charAt(0) == 'e' || solicitudInputDTO.getIdHecho().charAt(0) == 'd' ){
                Hecho hecho=hechoRepository.findById(solicitudInputDTO.getIdHecho());
                if(hecho == null)
                    throw new HechoInvalidoException("El hecho con id " + solicitudInputDTO.getIdHecho() + "no existe dentro del repositorio de hechos.");
                //if(hecho.getOrigen()!= Origen.FuenteDinamica){
                //   throw new HechoInvalidoException("El hecho con id " + solicitudInputDTO.getIdHecho() + "no tiene un origen dinamico");
                //}
                //se pueden eliminar all types of hechos
                SolicitudDeEliminacion solicitud = SolicitudDeEliminacion.of(hecho,solicitudInputDTO.getJustificacion(),null);
                solicitudDeEliminacionRepository.save(solicitud);

                return solicitudOutputDTO(solicitud);

            }else if(solicitudInputDTO.getIdHecho().charAt(0) == 'p'){
                return null;
                //todo si nos dicen que la fuente es proxy, como guardamos el hecho? falta entender eso, esperar respuesta de eze
            }else{
                throw new HechoInvalidoException("El hecho es de tipo desconocido");
            }

        }
    }

    @Override
    public void evaluar(Long id, boolean evaluacion) {
        SolicitudDeEliminacion solicitud = solicitudDeEliminacionRepository.findById(id);
        if(solicitud.evaluarSolicitud(evaluacion,null)){ //aca evaluamos, si fue aceptada, debemos hacer save del estado del hecho en el repo
            hechoRepository.save(solicitud.getHecho());
        }
        //no borramos del repositorio porque solo lo marcamos como eliminado, no hacemos un delete
        if(solicitud.getHecho().getOrigen() == Origen.FuenteProxy ){
            //todo posible solicitud de eliminacion a proxy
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
        solicitudOutputDTO.setIdHecho(solicitudDeEliminacion.getHecho().getId());
        return solicitudOutputDTO;
    }
}
