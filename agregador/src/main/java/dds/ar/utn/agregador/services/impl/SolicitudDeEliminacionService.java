package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.SolicitudInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.SolicitudOutputDTO;
import dds.ar.utn.agregador.services.IDetectorDeSpam;
import dds.ar.utn.agregador.services.impl.DetectorSpamBasico;
import dds.ar.utn.agregador.models.repositories.ISolicitudDeEliminacionRepository;
import dds.ar.utn.agregador.services.ISolicitudDeEliminacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SolicitudDeEliminacionService implements ISolicitudDeEliminacionService {

    @Autowired
    private ISolicitudDeEliminacionRepository solicitudDeEliminacionRepository;

    private final IDetectorDeSpam detectorDeSpam;

    public SolicitudDeEliminacionService(IDetectorDeSpam detectorDeSpam) {
        this.detectorDeSpam = detectorDeSpam;
    }

    @Override
    public SolicitudOutputDTO crear(SolicitudInputDTO solicitudInputDTO) {
        if(this.detectorDeSpam.esSpam(solicitudInputDTO.getJustificacion()))
            return null;
        else{
            //crear solicitud
            //devolver solicitud
            return null;
        }
    }

    @Override
    public void evaluar(Long id, boolean evaluacion) {

    }

    @Override
    public SolicitudOutputDTO findById(Long id) {
        return null;
    }
}
