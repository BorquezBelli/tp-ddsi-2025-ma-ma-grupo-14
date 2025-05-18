package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.ICondicionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.condicionesTipoInputs.*;
import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.colecciones.CondicionFactory;
import dds.ar.utn.agregador.models.entities.colecciones.CriterioDePertenencia;
import dds.ar.utn.agregador.models.entities.colecciones.ICondicion;
import dds.ar.utn.agregador.models.entities.colecciones.condicionesTipo.CondicionCategoria;
import dds.ar.utn.agregador.models.repositories.IColeccionRepository;
import dds.ar.utn.agregador.services.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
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
    public ColeccionOutputDTO findByHandle(String handle) {
        Coleccion coleccion = coleccionRepository.findByHandle(handle);
        return coleccionOutputDTO(coleccion);
    }

    @Override
    public ColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO) {
        Coleccion coleccion = Coleccion.of(null,coleccionInputDTO.getTitulo(),coleccionInputDTO.getDescripcion());
        coleccionRepository.save(coleccion);
        return coleccionOutputDTO(coleccion);
    }

    @Override
    public void eliminar(String handle) {

    }

    @Override
    public List<HechoOutputDTO> navegarColeccion(String id, ICondicionInputDTO... condicionesInputDTO) {
        return List.of();
    }

    @Override
    public boolean establecerCriterioDePertenencia(String handle, ICondicionInputDTO... condicionesInputDTO) {
        ICondicion[] condiciones = Arrays.stream(condicionesInputDTO)
                .map(ColeccionService::obtenerCondicion)
                .toArray(ICondicion[]::new);
        CriterioDePertenencia criterioDePertenencia = new CriterioDePertenencia();
        if(criterioDePertenencia.agregarCondiciones(condiciones)){

            return true;
        }else{
            return false;
        }
    }

    public static ICondicion obtenerCondicion(ICondicionInputDTO condicionInputDTO){
        //todo obtener condicion
        if(condicionInputDTO instanceof CondicionCategoriaInputDTO){
            return CondicionFactory.crearCondicionCategoria()
        }
        if(condicionInputDTO instanceof CondicionDescripcionInputDTO){
        }
        if(condicionInputDTO instanceof CondicionEtiquetaInputDTO){

        }
        if(condicionInputDTO instanceof CondicionIntervaloDeTiempoInputDTO){

        }
        if(condicionInputDTO instanceof CondicionOrigenInputDTO){

        }
        if(condicionInputDTO instanceof CondicionTituloInputDTO){

        }
        if(condicionInputDTO instanceof CondicionUbicacionInputDTO){

        }
        return null;
    }

    @Override
    public void actualizarColecciones(){

    }

    @Override
    public void actualizarColecciones() {

    }

    private ColeccionOutputDTO coleccionOutputDTO(Coleccion coleccion) {
        return new ColeccionOutputDTO(coleccion.getTitulo(), coleccion.getDescripcion(),coleccion.getHandle());
    }
}


