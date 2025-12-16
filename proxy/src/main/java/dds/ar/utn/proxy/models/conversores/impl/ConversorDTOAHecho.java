package dds.ar.utn.proxy.models.conversores.impl;

import dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.conversores.IConversorMultimediaDTOaMultimedia;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoAPIDesastresInputDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.MultimediaDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Categoria;
import dds.ar.utn.proxy.models.entities.ContenidoMultimedia;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.utils.INormalizador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class ConversorDTOAHecho implements IConversorDTOAHecho {
    @Autowired
    private IConversorMultimediaDTOaMultimedia conversorMultimediaDTOaMultimedia;

    @Autowired
    private INormalizador normalizador;

    @Override
    public Hecho convertirDTOAHecho(HechoOutputDTO dto, Categoria categoria) {
        return Hecho.of(
                dto.getId(),
                dto.getTitulo(),
                dto.getDescripcion(),
                categoria,
                dto.getLatitud(),
                dto.getLongitud(),
                dto.getProvincia(),
                dto.getMunicipio(),
                dto.getCiudad(),
                normalizador.normalizarFecha(dto.getFechaAcontecimiento()),
                normalizador.normalizarFecha(dto.getFechaReporte()),
                convertirMultimedia((Set<MultimediaDTO>) dto.getContenidoMultimediaDTO()),
                dto.getTipoDeOrigen(),
                dto.getIdProxy()
        );
    }

    private Set<ContenidoMultimedia> convertirMultimedia(Set<MultimediaDTO> multimediaDTOs) {

        if (multimediaDTOs == null || multimediaDTOs.isEmpty()){
            return Collections.emptySet(); //Esto es para los hechos que NO tienen multimedia, osea, los de la API.
        }else {
            return multimediaDTOs.stream()
                    .map(contenido -> conversorMultimediaDTOaMultimedia.convertirMultimediaDTOaMultimedia(contenido)).collect(Collectors.toSet());
        }

    }
}
