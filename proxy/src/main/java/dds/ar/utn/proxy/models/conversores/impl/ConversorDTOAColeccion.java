package dds.ar.utn.proxy.models.conversores.impl;

import dds.ar.utn.proxy.models.conversores.IConversorDTOAColeccion;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionMetamapaDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;
import org.springframework.stereotype.Component;

@Component
public class ConversorDTOAColeccion implements IConversorDTOAColeccion {
    @Override
    public Coleccion convertirDTOAColeccion(ColeccionMetamapaDTO dto) {
        return Coleccion.of(
                dto.getTitulo(),
                dto.getDescripcion(),
                dto.getHandle(),
                dto.getIdFuente()
                );
    }
}
