package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CondicionInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.repositories.IColeccionRepository;
import dds.ar.utn.agregador.services.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColeccionService implements IColeccionService {

    @Autowired
    private IColeccionRepository coleccionRepository;

    @Override
    public List<ColeccionOutputDTO> findAll() {
        List<Coleccion> colecciones = this.coleccionRepository.findAll();
        return colecciones.stream().map(this::coleccionOutputDTO).toList();
    }

    @Override
    public ColeccionOutputDTO findById(String id) {
        Coleccion coleccion = coleccionRepository.findById(id);
        return coleccionOutputDTO(coleccion);
    }

    @Override
    public ColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO) {

        return null;
    }

    @Override
    public void eliminar(String id) {

    }

    @Override
    public List<HechoOutputDTO> navegarColeccion(String id, CondicionInputDTO... condicionesInputDTO) {
        return List.of();
    }

    @Override
    public void establecerCriterioDePertenencia(String id, CondicionInputDTO... condicionesInputDTO) {

    }

    @Override
    public void actualizarColecciones() {

    }

    private ColeccionOutputDTO coleccionOutputDTO(Coleccion coleccion) {
        return new ColeccionOutputDTO(coleccion.getTitulo(), coleccion.getDescripcion());
    }
}


