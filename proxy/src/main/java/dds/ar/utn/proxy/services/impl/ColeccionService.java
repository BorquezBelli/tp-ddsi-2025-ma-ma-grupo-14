package dds.ar.utn.proxy.services.impl;

import dds.ar.utn.proxy.models.conversores.IConversorColeccionADTO;
import dds.ar.utn.proxy.models.conversores.IConversorHechoADTO;
import dds.ar.utn.proxy.models.conversores.impl.ConversorDTOAColeccion;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.ColeccionMetamapaDTO;
import dds.ar.utn.proxy.models.dtos.output.ColeccionOutputDTO;
import dds.ar.utn.proxy.models.dtos.output.HechoOutputDTO;
import dds.ar.utn.proxy.models.entities.Coleccion;
import dds.ar.utn.proxy.models.entities.Filtro;
import dds.ar.utn.proxy.models.fuentes.IGestorDeFuentes;
import dds.ar.utn.proxy.models.repositories.IColeccionRepository;
import dds.ar.utn.proxy.services.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColeccionService implements IColeccionService {
    private final IGestorDeFuentes gestorFuentes;
    private final IColeccionRepository coleccionRepository;
    @Autowired
    private IConversorHechoADTO conversorHechoADTO;
    @Autowired
    private IConversorColeccionADTO conversorColeccionADTO;
    @Autowired
    private ConversorDTOAColeccion conversorDTOAColeccion;


    public ColeccionService(IGestorDeFuentes gestorFuentes, IColeccionRepository coleccionRepository) {

        this.gestorFuentes = gestorFuentes;
        this.coleccionRepository = coleccionRepository;
    }


    @Override
    public List<ColeccionOutputDTO> buscarTodasLasColecciones() {
        List<ColeccionMetamapaDTO> todasLasColeccionesMetamapaDTO = gestorFuentes.buscarTodasLasColecciones();

        todasLasColeccionesMetamapaDTO.forEach(dto ->{
                Coleccion coleccionNueva = conversorDTOAColeccion.convertirDTOAColeccion(dto);

                coleccionRepository.findById(coleccionNueva.getId()).ifPresent(coleccion -> {
                    coleccionNueva.setEliminada(Boolean.TRUE.equals(coleccion.getEliminada()));
                });
                coleccionRepository.save(coleccionNueva);
        }
        );

        return coleccionRepository.findByEliminada(false).stream()
                .map(conversorColeccionADTO::convertirColeccionADTO)
                .toList();

    }

    @Override
    public List<ColeccionOutputDTO> buscarTodasLasColeccionesActualizadas(String fechaActualizacion) {
        return List.of();
    }

    @Override
    public void eliminarColeccion(String id) {

    }

    @Override
    public List<HechoOutputDTO> navegarColeccion(String id, String modoDeNavegacion, Filtro filtro) {
        return List.of();
    }
}
