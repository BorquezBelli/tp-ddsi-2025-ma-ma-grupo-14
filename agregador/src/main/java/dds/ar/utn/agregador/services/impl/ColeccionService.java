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
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.datos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.OriginTransformer;
import dds.ar.utn.agregador.models.repositories.ICategoriaRepository;
import dds.ar.utn.agregador.models.repositories.IColeccionRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.UUID;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

@Service
public class ColeccionService implements IColeccionService {


    @Autowired
    private IColeccionRepository coleccionRepository;

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IHechoRepository hechoRepository;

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

        String handle = UUID.randomUUID().toString().replaceAll("-", ""); //service genera handle
        Coleccion coleccion = Coleccion.of(handle,coleccionInputDTO.getTitulo(),coleccionInputDTO.getDescripcion());//service crea coleccion (le pasa handle)
        coleccionRepository.save(coleccion);//service hace save(coleccion)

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
                .map(this::obtenerCondicion)
                .toArray(ICondicion[]::new);
        CriterioDePertenencia criterioDePertenencia = new CriterioDePertenencia();
        if(criterioDePertenencia.agregarCondiciones(condiciones)){
            coleccionRepository.findByHandle(handle).setCriterioDePertenencia(criterioDePertenencia);
            return true;
        }else{
            return false;
        }
    }

    public ICondicion obtenerCondicion(ICondicionInputDTO condicionInputDTO){
        if(condicionInputDTO instanceof CondicionCategoriaInputDTO){
            Categoria categoria = categoriaRepository.findByNombre(((CondicionCategoriaInputDTO) condicionInputDTO).getCategoria());
            return CondicionFactory.crearCondicionCategoria(categoria);
            //asumo que la categoria ya existe
        }
        if(condicionInputDTO instanceof CondicionDescripcionInputDTO){
            return CondicionFactory.crearCondicionDescripcion(((CondicionDescripcionInputDTO) condicionInputDTO).getDescripcion());
        }
        if(condicionInputDTO instanceof CondicionEtiquetaInputDTO){
            Etiqueta etiqueta = Etiqueta.of(null, ((CondicionEtiquetaInputDTO) condicionInputDTO).getIdEtiqueta());
            //para que me interesa el nombre si yo comparo por id
            //ahi hay un error
            //todo ver eso
            return CondicionFactory.crearCondicionEtiqueta(etiqueta);
        }
        if(condicionInputDTO instanceof CondicionIntervaloDeTiempoInputDTO){
            return CondicionFactory.crearCondicionIntervaloDeTiempo(
                    LocalDate.parse(((CondicionIntervaloDeTiempoInputDTO) condicionInputDTO).getFechaBase(),DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                    LocalDate.parse(((CondicionIntervaloDeTiempoInputDTO) condicionInputDTO).getFechaFinal(),DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        }
        if(condicionInputDTO instanceof CondicionOrigenInputDTO){
            return CondicionFactory.crearCondicionOrigen(OriginTransformer.transform(((CondicionOrigenInputDTO) condicionInputDTO).getOrigen()));
        }
        if(condicionInputDTO instanceof CondicionTituloInputDTO){
            return CondicionFactory.crearCondicionTitulo(((CondicionTituloInputDTO) condicionInputDTO).getTitulo());
        }
        if(condicionInputDTO instanceof CondicionUbicacionInputDTO){
            double latitud = ((CondicionUbicacionInputDTO) condicionInputDTO).getLatitud();
            double longitud = ((CondicionUbicacionInputDTO) condicionInputDTO).getLongitud();
            return CondicionFactory.crearCondicionUbicacion(Ubicacion.of(latitud,longitud));
        }
        return null;
    }

    @Override
    public void actualizarColecciones() {
        List<Coleccion> colecciones = coleccionRepository.findAll();
        colecciones.forEach(coleccion -> {
           List<Hecho> hechos= hechoRepository.findAll();//tené en cuenta que en el repo de hechos NO estan los hechos proxy
           hechos.forEach(coleccion::agregarSiSiCumpleCriterio);
           coleccionRepository.save(coleccion); //todo preguntar si ahora con listas como persistencia, esta linea es medio al pedo, no?
        });
    }

    private ColeccionOutputDTO coleccionOutputDTO(Coleccion coleccion) {
        return new ColeccionOutputDTO(coleccion.getTitulo(), coleccion.getDescripcion(),coleccion.getHandle());
    }
}


