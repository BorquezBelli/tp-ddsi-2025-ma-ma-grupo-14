package dds.ar.utn.proxy.models.conversores.impl;

import dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.entities.Categoria;
import dds.ar.utn.proxy.models.entities.Hecho;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ConversorDTOAHecho implements IConversorDTOAHecho {
    @Override
    public Hecho convertirDTOAHecho(HechoServiciosExternosDTO dto, Categoria categoria) {
        return Hecho.of(
                dto.getId(),
                dto.getTitulo(),
                dto.getDescripcion(),
                categoria,
                dto.getLatitud(),
                dto.getLongitud(),
                dto.getFecha_hecho(),
                dto.getCreated_at(),
                dto.getTipoContenidoMultimedia(),
                dto.getPath(),
                false,
                true
        );
    }
}
