package dds.ar.utn.proxy.models.conversores.impl;

import dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import org.springframework.stereotype.Component;

@Component
public class ConversorDTOAHecho implements IConversorDTOAHecho {
    @Override
    public Hecho convertirDTOAHecho(HechoServiciosExternosDTO dto, String idFuente) {
        return Hecho.of(
                idFuente,
                dto.getId(),//Le pongo ese : para que despues con la funcion SPLIT poder sacar el ID exacto por si lo necesito
                dto.getTitulo(),
                dto.getDescripcion(),
                dto.getCategoria(),
                dto.getLatitud(),
                dto.getLongitud(),
                dto.getFecha_hecho(),
                dto.getTipoContenidoMultimedia(),
                dto.getPath(),
                false);
    }
}
