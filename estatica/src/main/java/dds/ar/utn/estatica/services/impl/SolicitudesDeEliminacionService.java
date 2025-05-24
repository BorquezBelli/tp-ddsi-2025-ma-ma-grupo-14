package dds.ar.utn.estatica.services.impl;

import dds.ar.utn.estatica.models.dtos.output.SolicitudDeEliminacionOutputDTO;
import dds.ar.utn.estatica.models.entities.solicitudDeEliminacion.SolicitudDeEliminacion;
import dds.ar.utn.estatica.models.repositories.ISolicitudesDeEliminacionRepository;
import dds.ar.utn.estatica.services.ISeederService;
import dds.ar.utn.estatica.services.ISolicitudesDeEliminacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SolicitudesDeEliminacionService implements ISolicitudesDeEliminacionService {

    @Autowired
    private ISolicitudesDeEliminacionRepository solicitudesDeEliminacionRepository;

    @Autowired
    private ISeederService seederService;

    @Override
    public List<SolicitudDeEliminacionOutputDTO> buscarTodas() {
        List<SolicitudDeEliminacion> solicitudesDeEliminacion = solicitudesDeEliminacionRepository.findAll();
        return solicitudesDeEliminacion
                .stream()
                .map(this::solicitudDeEliminacionOutputDTO)
                .toList();
    }

    private SolicitudDeEliminacionOutputDTO solicitudDeEliminacionOutputDTO(SolicitudDeEliminacion solicitudDeEliminacion) {
        SolicitudDeEliminacionOutputDTO solicitudDTO = new SolicitudDeEliminacionOutputDTO();
        solicitudDTO.setId(solicitudDeEliminacion.getSolicitudId());
        solicitudDTO.setJustificacion(solicitudDeEliminacion.getJustificacion());
        solicitudDTO.setHechoId(solicitudDeEliminacion.getHecho().getHechoId());
        solicitudDTO.setFechaYHoraDeCreacion(solicitudDeEliminacion.getFechaYHoraDeCreacion().toString());
        solicitudDTO.setFechaYHoraDeEvaluacion(solicitudDeEliminacion.getFechaYHoraDeEvaluacion().toString());
        solicitudDTO.setNombreDeEvaluador(solicitudDeEliminacion.getNombreDeEvaluador());
        solicitudDTO.setEstado(solicitudDeEliminacion.getEstado().toString());
        return solicitudDTO;
    }
}
