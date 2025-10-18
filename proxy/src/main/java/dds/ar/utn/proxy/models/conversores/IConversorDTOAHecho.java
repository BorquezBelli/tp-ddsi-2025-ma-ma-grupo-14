package dds.ar.utn.proxy.models.conversores;

import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoAPIDesastresInputDTO;
import dds.ar.utn.proxy.models.entities.Categoria;
import dds.ar.utn.proxy.models.entities.Hecho;

public interface IConversorDTOAHecho {
    Hecho convertirDTOAHecho(HechoAPIDesastresInputDTO dto, Categoria categoria);
}
