package dds.ar.utn.services;

import dds.ar.utn.models.dto.output.CiudadDTO;
import dds.ar.utn.models.dto.output.MunicipioDTO;
import dds.ar.utn.models.dto.output.ProvinciaDTO;

import java.util.List;

public interface IGeoRefService {

    List<ProvinciaDTO> findAllProvincias();

    List<MunicipioDTO> findAllMunicipios(String geoRefIdProvincia);

    List<CiudadDTO> findAllCiudades(String geoRefIdMunicipio);



}
