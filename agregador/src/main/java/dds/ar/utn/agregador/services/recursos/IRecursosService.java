package dds.ar.utn.agregador.services.recursos;

import dds.ar.utn.agregador.models.dto.outputs.*;
public interface IRecursosService {

    CategoriasDTO getCategorias();
    ProvinciasDTO getProvincias();
    MunicipiosDTO getMunicipios();
    CiudadesDTO getCiudades();
    ListaFuentesDTO getFuentes();
    OrigenesDTO getOrigenes();
}
