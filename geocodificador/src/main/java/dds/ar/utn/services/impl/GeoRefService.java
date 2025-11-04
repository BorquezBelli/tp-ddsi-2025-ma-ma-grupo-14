package dds.ar.utn.services.impl;

import dds.ar.utn.models.dto.ProvinciaDTO;
import dds.ar.utn.models.entities.Provincia;
import dds.ar.utn.models.repositories.ILocalidadRepository;
import dds.ar.utn.models.repositories.IMunicipioRepository;
import dds.ar.utn.models.repositories.IProvinciaRepository;
import dds.ar.utn.services.IGeoRefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeoRefService implements IGeoRefService {

    @Autowired
    private IProvinciaRepository provinciaRepository;

    @Autowired
    private IMunicipioRepository municipioRepository;

    @Autowired
    private ILocalidadRepository localidadRepository;

    @Override
    public List<ProvinciaDTO> findAllProvincias(){
        return this.provinciaRepository.findAll()
                .stream()
                .map(this::provinciaDTO)
                .sorted(/* String.CASE_INSENSITIVE_ORDER*/)
                .toList();
    }

    private ProvinciaDTO provinciaDTO(Provincia provincia){
        ProvinciaDTO dto = new ProvinciaDTO();
        dto.setName(provincia.getNombre());
        return dto;
    }
}
