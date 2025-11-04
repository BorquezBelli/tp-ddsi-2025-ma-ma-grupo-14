package dds.ar.utn.services;

import dds.ar.utn.models.dto.ProvinciaDTO;

import java.util.List;

public interface IGeoRefService {
    List<ProvinciaDTO> findAllProvincias();
}
