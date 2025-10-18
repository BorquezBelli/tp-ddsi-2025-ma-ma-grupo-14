package dds.ar.utn.proxy.models.conversores;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoAPIDesastresInputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Categoria;
import dds.ar.utn.proxy.models.entities.Hecho;

public interface IConversorDTOAHecho {
    Hecho convertirDTOAHecho(HechoOutputDTO dto, Categoria categoria);
}
