package dds.ar.utn.dinamica.services.impl;

import dds.ar.utn.dinamica.models.dtos.output.ContribuyenteOutputDTO;
import dds.ar.utn.dinamica.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.dinamica.models.entities.Contribuyente;
import dds.ar.utn.dinamica.models.entities.Hecho;
import dds.ar.utn.dinamica.models.repositories.IContribuyenteRepository;
import dds.ar.utn.dinamica.services.IContribuyenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
//Para esta entrega me alcanza con el ID del contribuyente
@Service
public class ContribuyenteService implements IContribuyenteService {
    @Autowired
    private IContribuyenteRepository contribuyenteRepository;

    @Override
    public List<ContribuyenteOutputDTO> findAll() {
        return this.contribuyenteRepository.findAll().stream().map(this::contribuyenteOutputDTO).toList();
    }

    private ContribuyenteOutputDTO contribuyenteOutputDTO(Contribuyente contribuyente){
        ContribuyenteOutputDTO dto = new ContribuyenteOutputDTO();
        dto.setId(contribuyente.getId());
        dto.setNombre(contribuyente.getNombre());
        dto.setApellido(contribuyente.getApellido());
        dto.setFechaNacimiento(contribuyente.getFechaNacimiento());

        return dto;
    }
}
