package dds.ar.utn.agregador.services.colecciones.impl;

import dds.ar.utn.agregador.models.dto.externals.outputs.ColeccionEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.CrearColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;

import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.MostrarColeccionOutputDTO;
import dds.ar.utn.agregador.models.entities.colecciones.*;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.CriterioFactory;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.IModoDeNavegacion;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.ModoDeNavegacion;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.ModoDeNavegacionConverter;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Coordenada;
import dds.ar.utn.agregador.models.exceptions.ColeccionNoExisteException;
import dds.ar.utn.agregador.models.exceptions.FuenteNoExisteException;
import dds.ar.utn.agregador.models.exceptions.ModoDeNavegacionNoEspecificadoException;
import dds.ar.utn.agregador.models.repositories.IColeccionRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;

import dds.ar.utn.agregador.models.repositories.IFuenteRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForColeccionScheduler;
import dds.ar.utn.agregador.services.colecciones.IColeccionService;
import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForEstadisticasController;
import dds.ar.utn.agregador.utils.INormalizador;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ColeccionService implements IColeccionService, IColeccionServiceForColeccionScheduler, IColeccionServiceForEstadisticasController {

    @Autowired
    private IColeccionRepository coleccionRepository;

    @Autowired
    private IFuenteRepository fuenteRepository;

    @Autowired
    private IHechoRepository hechoRepository;

    @Autowired
    private INormalizador normalizador;


    @Override
    public List<MostrarColeccionOutputDTO> findAll() {

        List<Coleccion> coleccionesPersistidas = this.coleccionRepository.findByEliminada(Boolean.FALSE);

        List<Fuente> fuentesProxy = this.fuenteRepository.findByTipo(TipoDeFuente.PROXY);

        List<Coleccion> coleccionesMetamappa = fuentesProxy.stream().flatMap(f -> f.pedirColeccionesMetamapaVacias().stream()).toList();

        List<Coleccion> todasLasColecciones = new ArrayList<>(coleccionesPersistidas);

        todasLasColecciones.addAll(coleccionesMetamappa);

        return todasLasColecciones.stream().map(MostrarColeccionOutputDTO::of).toList();
    }

    @Override
    public ColeccionOutputDTO findById(String id, Long idFuenteProxy) {
        return ColeccionOutputDTO.of(coleccionRepository.findColeccionById(id));
    }

    @Override
    public MostrarColeccionOutputDTO crear(CrearColeccionInputDTO crearColeccionInputDTO) {

        List<Criterio> criteriosDePertenencia = null;

        criteriosDePertenencia = this.obtenerCriterios(crearColeccionInputDTO.getCriteriosInputDTO());
        //criteriosDePertenencia puede ser nulo, porque ColeccionInputDTO puede tener todos los elementos con null
        //esto se tiene que verificar

        Coleccion coleccion = Coleccion.of(
                crearColeccionInputDTO.getColeccionInputDTO().getTitulo(),
                crearColeccionInputDTO.getColeccionInputDTO().getDescripcion()
        );

        coleccion.agregarCriterios(criteriosDePertenencia);

        coleccion = coleccionRepository.save(coleccion);

        return MostrarColeccionOutputDTO.of(coleccion);

    }

    @Override
    public void eliminar(String id,Long idFuenteProxy) {

            Coleccion coleccion = null;

            if(idFuenteProxy != null) {
                Fuente fuenteProxy = fuenteRepository.findFuenteById(idFuenteProxy);
                if(fuenteProxy == null) {
                    throw new FuenteNoExisteException(String.format("No existe la fuente de id %d",idFuenteProxy));
                }
                fuenteProxy.eliminarColeccionMetamapa(id);
            }else{
                coleccion = coleccionRepository.findColeccionById(id);
                if(coleccion == null) {
                    throw new ColeccionNoExisteException(String.format("No existe la colección de id %s",id));
                }
                coleccion.marcarEliminada();
                coleccionRepository.save(coleccion);//marcar como eliminada y guardar
            }
    }

    @Override
    public List<HechoOutputDTO> navegarColeccion(String id, Long idFuenteProxy ,String idModoDeNavegacion, CriteriosInputDTO filtros) {

        List<Criterio> criteriosFiltro = this.obtenerCriterios(filtros);

        if (idModoDeNavegacion == null || (!idModoDeNavegacion.matches("(?i)curada") && !idModoDeNavegacion.matches("(?i)irrestricta")) )
            throw new ModoDeNavegacionNoEspecificadoException("El modo de navegación no fue especificado");

        ModoDeNavegacion tipoDeModoDeNavegacion = ModoDeNavegacion.valueOf(idModoDeNavegacion);

        IModoDeNavegacion modoDeNavegacion = ModoDeNavegacionConverter.obtenerModoDeNavegacion(tipoDeModoDeNavegacion);

        if( idFuenteProxy != null ) {
            Fuente fuenteProxy = fuenteRepository.findFuenteById(idFuenteProxy);
            if(fuenteProxy == null) {
                throw new FuenteNoExisteException(String.format("No existe la fuente de id %d",idFuenteProxy));
            }
            List<Hecho> hechos = fuenteProxy.navegarColeccionMetamapa(id,modoDeNavegacion,criteriosFiltro,normalizador);
            return hechos.stream().map(HechoOutputDTO::of).toList();
        }else{
            Coleccion coleccion = coleccionRepository.findColeccionById(id);
            if(coleccion == null) {
                throw new ColeccionNoExisteException(String.format("No existe la colección de id %s",id));
            }
            List <Hecho> hechos = modoDeNavegacion.obtenerHechosAcordeAModo(coleccion,criteriosFiltro);
            return hechos.stream().map(HechoOutputDTO::of).toList();
        }

    }

    @Override
    public void establecerCriteriosDePertenencia(String id, CriteriosInputDTO criteriosInputDTO) {

        //NO HAY CASO DE: AGREGAR CRITERIO, QUITAR CRITERIO
        //ES UNO SOLO, EN EL FRONT EL USUARIO MODIFICA LA LISTA Y MANDA TODA JUNTA

        List<Criterio> criterios = this.obtenerCriterios(criteriosInputDTO);

        Coleccion coleccion = coleccionRepository.findColeccionById(id);

        if(coleccion == null)
            throw new ColeccionNoExisteException(String.format("No existe la colección de id %s",id));

        /*
        todo consultar en entrega
        para algunos debería haber algun tipo de verificacion para que no tenga ya un criterio de este tipo
        es raro porque solo los conoce como interfaces
        lo que podemos hacer es que no tengan criterios, si no lista de categorias necesarias
        */

        coleccion.vaciarCriterios();

        coleccion.agregarCriterios(criterios);

        coleccionRepository.save(coleccion);
    }

    @Override
    public void agregarConsenso(String id, String idConsenso) {
        try {
            Consenso consenso = Consenso.valueOf(idConsenso.toUpperCase());
            Coleccion coleccion = coleccionRepository.findColeccionById(id);
            if(coleccion==null)
                return;
            coleccion.agregarConsenso(consenso);
            coleccionRepository.save(coleccion);
        } catch (IllegalArgumentException e) {
            return;
        }
    }

    @Override
    public void quitarConsenso(String id, String idConsenso) {
        try {
            Consenso consenso = Consenso.valueOf(idConsenso.toUpperCase());
            Coleccion coleccion = coleccionRepository.findColeccionById(id);
            if(coleccion==null)
                throw new ColeccionNoExisteException(String.format("No existe la colección de id %s",id));
            coleccion.quitarConsenso(consenso);
            coleccionRepository.save(coleccion);
        } catch ( IllegalArgumentException | ColeccionNoExisteException e) {
            return;
        }
    }

    @Override
    public void agregarFuente(String idColeccion, Long idFuente) {
        try {
            Fuente fuente = fuenteRepository.findFuenteById(idFuente);
            if(fuente==null)
                throw new FuenteNoExisteException(String.format("No existe la fuente de id %d",idFuente));
            Coleccion coleccion = coleccionRepository.findColeccionById(idColeccion);
            if(coleccion==null)
                throw new ColeccionNoExisteException(String.format("No existe la colección de id %s",idColeccion));
            coleccion.agregarFuente(fuente);
            coleccionRepository.save(coleccion);
        } catch (FuenteNoExisteException | ColeccionNoExisteException e ) {
            return;
        }
    }

    @Override
    public void quitarFuente(String idColeccion, Long idFuente) {
        try {
            Fuente fuente = fuenteRepository.findFuenteById(idFuente);
            if(fuente==null)
                throw new FuenteNoExisteException(String.format("No existe la fuente de id %d",idFuente));
            Coleccion coleccion = coleccionRepository.findColeccionById(idColeccion);
            if(coleccion==null)
                throw new ColeccionNoExisteException(String.format("No existe la colección de id %s",idColeccion));
            coleccion.quitarFuente(fuente);
            coleccionRepository.save(coleccion);
        } catch (FuenteNoExisteException | ColeccionNoExisteException e ) {
            return;
        }
    }

    private List<Criterio> obtenerCriterios(CriteriosInputDTO criteriosInputDTO){
        //
        List<Criterio> criterios = new ArrayList<Criterio>();
        //todo modificar despues de la entrega
        String titulo = criteriosInputDTO.getTitulo();
        //todo String nombreCategoria = criteriosInputDTO.getCategoria();
        String descripcion = criteriosInputDTO.getDescripcion();
        //todo Set<String> etiquetas = criteriosInputDTO.getEtiquetas();
        String fechaAcontecimientoDesde =criteriosInputDTO.getFechaAcontecimientoDesde();
        String fechaAcontecimientoHasta = criteriosInputDTO.getFechaAcontecimientoHasta();
        String fechaReporteDesde = criteriosInputDTO.getFechaReporteDesde();
        String fechaReporteHasta= criteriosInputDTO.getFechaReporteHasta();
        Double latitud = criteriosInputDTO.getLatitud();
        Double longitud = criteriosInputDTO.getLongitud();

        if(titulo!=null)
            criterios.add(CriterioFactory.crearCriterioTitulo(titulo));
        /*
        todo
        if(nombreCategoria!=null){

        }
        */

        if(descripcion!=null)
            criterios.add(CriterioFactory.crearCriterioDescripcion(descripcion));

        /* todo
        if(etiquetas != null){
            for(String nombreEtiqueta : criteriosInputDTO.getEtiquetas()){
                Etiqueta etiqueta = Etiqueta.of(nombreEtiqueta);
                criterios.add(CriterioFactory.crearCriterioEtiqueta(etiqueta));
            }
        }
        * */

        if(latitud!=null)//no necesito verificar los 2, ya se que si esta uno, esta el otro
            criterios.add(CriterioFactory.crearCriterioUbicacion(Coordenada.of(latitud,longitud)));

        if(fechaAcontecimientoDesde!=null)
            criterios.add(CriterioFactory.crearCriterioFechaAcontecimientoDesde(LocalDateTime.parse(fechaAcontecimientoDesde, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss"))));

        if(fechaAcontecimientoHasta!=null)
            criterios.add(CriterioFactory.crearCriterioFechaAcontecimientoHasta(LocalDateTime.parse(fechaAcontecimientoHasta, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss"))));

        if(fechaReporteDesde!=null)
            criterios.add(CriterioFactory.crearCriterioFechaReporteDesde(LocalDateTime.parse(fechaReporteDesde, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss"))));

        if(fechaReporteHasta!=null)
            criterios.add(CriterioFactory.crearCriterioFechaReporteHasta(LocalDateTime.parse(fechaReporteHasta, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss"))));


        return criterios;
    }

    @Transactional
    @Override
    public Void actualizarColecciones() {

        List<Coleccion> colecciones = this.coleccionRepository.findByEliminada(Boolean.FALSE);
        Set<Hecho> hechos = this.hechoRepository.findByEliminado(Boolean.FALSE);
        Set<Hecho> hechosRecalculablesEnTodasLasColecciones = hechos.stream().filter(Hecho::getDebeRecalcularseEnTodasLasColecciones).collect(Collectors.toSet());

        colecciones.forEach(c -> {
            if(c.getDebeActualizarsePorCompleto()){
                c.vaciar();
                c.calcularHechos(hechos);//LA COLECCION DEBE FIJARSE QUE LA FUENTE ESTÉ EN SU PROPIA LISTA
                c.setDebeActualizarsePorCompleto(Boolean.FALSE);
            }else{
                c.quitarHechosARecalcular();
                c.calcularHechos(hechosRecalculablesEnTodasLasColecciones);//NUEVOS O MODIFICADOS EN REPO // LA COLECCION DEBE FIJARSE QUE LA FUENTE ESTÉ EN SU PROPIA LISTA
                        //si alguno ya pertencia, no hay problema, si no pertencia,ahora pertenece
            }
        });

        hechosRecalculablesEnTodasLasColecciones.forEach(h -> {
            h.setDebeRecalcularseEnTodasLasColecciones(Boolean.FALSE);
        });

        hechoRepository.saveAll(hechosRecalculablesEnTodasLasColecciones);
        coleccionRepository.saveAll(colecciones);

        return null;
    }

    @Override
    public List<ColeccionEstadisticasDTO> informarColecciones() {

        List<ColeccionEstadisticasDTO> coleccionEstadisticasDTOS = new ArrayList<>();

        List<Coleccion> colecciones = this.coleccionRepository.findAll();
        //tenemos de las colecciones persistidas con los hechos persistidos, pero NO los hechos metamapa

        List<Fuente> fuentesProxy = this.fuenteRepository.findByTipo(TipoDeFuente.PROXY);

        List<Coleccion> coleccionesMetamapa = fuentesProxy.stream().flatMap(f -> f.pedirColeccionesMetamapa(normalizador).stream()).toList();

        colecciones.addAll(coleccionesMetamapa);

        colecciones.forEach(coleccion -> {
            ColeccionEstadisticasDTO coleccionEstadisticasDTO = new ColeccionEstadisticasDTO();
            coleccionEstadisticasDTO.setId(coleccion.getId());
            coleccionEstadisticasDTO.setTitulo(coleccion.getTitulo());
            coleccionEstadisticasDTO.setHechos(
                    coleccion.obtenerHechos(null).stream().map(HechoEstadisticasDTO::of).toList() //TODO EN la clase COLECCION se explica por qué da igual si es una coleccion interna o externa
            );
            coleccionEstadisticasDTO.setEliminada(coleccion.getEliminada());

            coleccionEstadisticasDTOS.add(coleccionEstadisticasDTO);
        });

        return coleccionEstadisticasDTOS;

    }
}