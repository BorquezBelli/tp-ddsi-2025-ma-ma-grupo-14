package dds.ar.utn.agregador.services.colecciones.impl;

import dds.ar.utn.agregador.models.dto.externals.outputs.ColeccionEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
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
import dds.ar.utn.agregador.models.entities.hechos.TipoDeOrigen;
import dds.ar.utn.agregador.models.entities.hechos.contenido.*;
import dds.ar.utn.agregador.models.exceptions.ColeccionNoExisteException;
import dds.ar.utn.agregador.models.exceptions.FuenteNoExisteException;
import dds.ar.utn.agregador.models.exceptions.ModoDeNavegacionNoEspecificadoException;
import dds.ar.utn.agregador.models.exceptions.TipoDeOrigenInvalidoException;
import dds.ar.utn.agregador.models.repositories.IColeccionRepository;
import java.time.LocalDateTime;

import dds.ar.utn.agregador.models.repositories.IFuenteRepository;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForColeccionScheduler;
import dds.ar.utn.agregador.services.colecciones.IColeccionService;
import dds.ar.utn.agregador.services.colecciones.IColeccionServiceForEstadisticasController;
import dds.ar.utn.agregador.utils.INormalizador;
import dds.ar.utn.agregador.utils.IServicioEstadisticas;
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

    @Autowired
    private IServicioEstadisticas servicioEstadisticas;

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
    public MostrarColeccionOutputDTO crear(ColeccionInputDTO coleccionInputDTO) {

        CriteriosInputDTO criteriosInputDTO = this.obtenerCriteriosInputDTO(
                coleccionInputDTO.getCategoria(),
                coleccionInputDTO.getLocalidad(),
                coleccionInputDTO.getMunicipio(),
                coleccionInputDTO.getProvincia(),
                coleccionInputDTO.getTipoDeOrigen(),
                coleccionInputDTO.getFechaAcontecimientoMinima(),
                coleccionInputDTO.getFechaAcontecimientoMaxima(),
                coleccionInputDTO.getFechaCargaMinima(),
                coleccionInputDTO.getFechaCargaMaxima()
        );

        List<Criterio> criteriosDePertenencia = this.obtenerCriterios(criteriosInputDTO);

        final Coleccion coleccion = Coleccion.of(
                coleccionInputDTO.getTitulo(),
                coleccionInputDTO.getDescripcion()
        );

        coleccion.agregarCriterios(criteriosDePertenencia);

        coleccionInputDTO.getFuentes().forEach(id->{
            coleccion.agregarFuente(fuenteRepository.findFuenteById(id));
        });

        coleccionInputDTO.getConsensos().forEach(consenso->{
            coleccion.agregarConsenso(Consenso.valueOf(consenso));
        });

        coleccion.calcularHechos(hechoRepository.findByEliminado(Boolean.FALSE)); //debemos calcular todos los hechos

        coleccion.setUltimaFechaActualizacion(LocalDateTime.now());

        coleccionRepository.save(coleccion);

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

            servicioEstadisticas.informarEliminacionDeColeccion(id);
    }

    @Override
    public List<HechoOutputDTO> navegarColeccion(String id, Long idFuenteProxy ,String idModoDeNavegacion, CriteriosInputDTO filtros) {

        List<Criterio> criteriosFiltro = this.obtenerCriterios(filtros);

        if (!idModoDeNavegacion.matches("(?i)curada") && !idModoDeNavegacion.matches("(?i)irrestricta"))
            throw new ModoDeNavegacionNoEspecificadoException("El modo de navegación no fue especificado correctamente.");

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
            List <Hecho> hechos = modoDeNavegacion.obtenerHechosAcordeAModo(coleccion,criteriosFiltro,normalizador);
            return hechos.stream().map(HechoOutputDTO::of).toList();
        }

    }

    @Override
    public MostrarColeccionOutputDTO editar(ColeccionInputDTO coleccionInputDTO) {

        String id = coleccionInputDTO.getIdDeColeccion();

        Coleccion coleccion = coleccionRepository.findColeccionById(id);

        if(coleccion == null)
            throw new ColeccionNoExisteException(String.format("No existe la colección de id %s",id));

        // actualizar consensos
        Set<Consenso> consensos = coleccionInputDTO.getConsensos().stream().map(Consenso::valueOf).collect(Collectors.toSet());

        coleccion.vaciarConsensos();

        consensos.forEach(coleccion::agregarConsenso);

        // actualizar fuentes

        coleccion.vaciarFuentes();
        coleccionInputDTO.getFuentes().forEach(idFuente -> {
            Fuente fuente = fuenteRepository.findFuenteById(idFuente);

            if(fuente==null)
                throw new FuenteNoExisteException(String.format("No existe la fuente de id %d",idFuente));

            coleccion.agregarFuente(fuente);
        });


        //actualizar criterios

        CriteriosInputDTO criteriosInputDTO = this.obtenerCriteriosInputDTO(
                coleccionInputDTO.getCategoria(),
                coleccionInputDTO.getLocalidad(),
                coleccionInputDTO.getMunicipio(),
                coleccionInputDTO.getProvincia(),
                coleccionInputDTO.getTipoDeOrigen(),
                coleccionInputDTO.getFechaAcontecimientoMinima(),
                coleccionInputDTO.getFechaAcontecimientoMaxima(),
                coleccionInputDTO.getFechaCargaMinima(),
                coleccionInputDTO.getFechaCargaMaxima()
        );

        List<Criterio> criteriosDePertenencia = this.obtenerCriterios(criteriosInputDTO);

        coleccion.vaciarCriterios();

        coleccion.agregarCriterios(criteriosDePertenencia);

        coleccion.setUltimaFechaActualizacion(LocalDateTime.now());

        coleccionRepository.save(coleccion);

        //Lamentablemente no se hace la verificación de que todos la fuente haya efectivamente sido modificada, se hará solo en el front

        return MostrarColeccionOutputDTO.of(coleccion);

    }

    @Override
    public CriteriosInputDTO obtenerCriteriosInputDTO(String categoria, String localidad, String municipio, String provincia,String tipoDeOrigen, String fechaAcontecimientoDesde, String fechaAcontecimientoHasta, String fechaReporteDesde, String fechaReporteHasta) {
        CriteriosInputDTO criteriosInputDTO = new CriteriosInputDTO();

        if(categoria!=null)
            criteriosInputDTO.setCategoria(categoria);

        if (localidad != null)
            criteriosInputDTO.setLocalidad(localidad);

        if (municipio != null)
            criteriosInputDTO.setMunicipio(municipio);
        if (provincia != null)
            criteriosInputDTO.setProvincia(provincia);
        if (tipoDeOrigen != null)
            criteriosInputDTO.setTipoDeOrigen(tipoDeOrigen);
        if (fechaAcontecimientoDesde != null)
            criteriosInputDTO.setFechaAcontecimientoDesde(fechaAcontecimientoDesde);
        if (fechaAcontecimientoHasta != null)
            criteriosInputDTO.setFechaAcontecimientoHasta(fechaAcontecimientoHasta);
        if (fechaReporteDesde != null)
            criteriosInputDTO.setFechaReporteDesde(fechaReporteDesde);
        if (fechaReporteHasta != null)
            criteriosInputDTO.setFechaReporteHasta(fechaReporteHasta);

        return criteriosInputDTO;
    }


    private List<Criterio> obtenerCriterios(CriteriosInputDTO criteriosInputDTO){

        List<Criterio> criterios = new ArrayList<Criterio>();

        String nombreCategoria = criteriosInputDTO.getCategoria();
        String nombreLocalidad = criteriosInputDTO.getLocalidad();
        String nombreMunicipio = criteriosInputDTO.getMunicipio();
        String nombreProvincia = criteriosInputDTO.getProvincia();
        String fechaAcontecimientoDesde = criteriosInputDTO.getFechaAcontecimientoDesde();
        String fechaAcontecimientoHasta = criteriosInputDTO.getFechaAcontecimientoHasta();
        String fechaReporteDesde = criteriosInputDTO.getFechaReporteDesde();
        String fechaReporteHasta = criteriosInputDTO.getFechaReporteHasta();
        String tipoDeOrigen = criteriosInputDTO.getTipoDeOrigen();

        if(nombreCategoria!=null){
            Categoria categoria = Categoria.of(normalizador.normalizar(nombreCategoria), nombreCategoria);
            criterios.add(CriterioFactory.crearCriterioCategoria(categoria));
        }

        if(nombreLocalidad!=null){
            Localidad localidad = Localidad.of(nombreLocalidad, normalizador.normalizar(nombreLocalidad));
            criterios.add(CriterioFactory.crearCriterioLocalidad(localidad));
        }
        if(nombreMunicipio!=null){
            Municipio municipio = Municipio.of(nombreMunicipio, normalizador.normalizar(nombreMunicipio));
            criterios.add(CriterioFactory.crearCriterioMunicipio(municipio));
        }
        if(nombreProvincia!=null){
            Provincia provincia = Provincia.of(nombreProvincia, normalizador.normalizar(nombreProvincia));
            criterios.add(CriterioFactory.crearCriterioProvincia(provincia));
        }

        if(fechaAcontecimientoDesde!=null)
            criterios.add(CriterioFactory.crearCriterioFechaAcontecimientoDesde(LocalDateTime.parse(fechaAcontecimientoDesde, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss"))));
        if(fechaAcontecimientoHasta!=null)
            criterios.add(CriterioFactory.crearCriterioFechaAcontecimientoHasta(LocalDateTime.parse(fechaAcontecimientoHasta, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss"))));
        if(fechaReporteDesde!=null)
            criterios.add(CriterioFactory.crearCriterioFechaReporteDesde(LocalDateTime.parse(fechaReporteDesde, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss"))));
        if(fechaReporteHasta!=null)
            criterios.add(CriterioFactory.crearCriterioFechaReporteHasta(LocalDateTime.parse(fechaReporteHasta, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss"))));

        if(tipoDeOrigen!=null){
            TipoDeOrigen origen;
            try {
                origen = TipoDeOrigen.valueOf(tipoDeOrigen.toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new TipoDeOrigenInvalidoException("El TipoDeOrigen: " + tipoDeOrigen + " es invalido.");
            }
            criterios.add(CriterioFactory.crearCriterioTipoDeOrigen(origen));
        }

        return criterios;
    }

    @Transactional
    @Override
    public Void actualizarColecciones() {

        List<Coleccion> colecciones = this.coleccionRepository.findByEliminada(Boolean.FALSE);
        Set<Hecho> hechos = this.hechoRepository.findByEliminado(Boolean.FALSE);
        Set<Hecho> hechosRecalculablesEnTodasLasColecciones = hechos.stream().filter(hecho -> hecho.getUltimaFechaActualizacion().isAfter(LocalDateTime.now().minusHours(1))).collect(Collectors.toSet()); //'1' porque las colecciones se actualizan cada una hora

        colecciones.forEach(coleccion -> {
            if(coleccion.getUltimaFechaActualizacion().isAfter(LocalDateTime.now().minusHours(1))) { // '1' porque las colecciones se actualizan cada una hora
                coleccion.vaciar();
                coleccion.calcularHechos(hechos);//LA COLECCION DEBE FIJARSE QUE LA FUENTE ESTÉ EN SU PROPIA LISTA
                coleccion.setUltimaFechaCambioDeContenido(LocalDateTime.now());

                // Si se actualizó (consensos, fuentes, etc), cambia el contenido
            }else{
                Set<Hecho> contenidoAntesDelCambio = coleccion.getHechos();
                coleccion.quitarHechos(hechosRecalculablesEnTodasLasColecciones);
                //se quitan los hechos de la coleccion que pertenezcan a "hechosRecalculablesEnTodasLasColecciones"
                coleccion.calcularHechos(hechosRecalculablesEnTodasLasColecciones);//NUEVOS O MODIFICADOS EN REPO // LA COLECCION DEBE FIJARSE QUE LA FUENTE ESTÉ EN SU PROPIA LISTA
                //recalculamos la coleccion
                Set<Hecho> contenidoDespuesDelCambio = coleccion.getHechos();


                if(contenidoAntesDelCambio.containsAll(contenidoDespuesDelCambio) && contenidoDespuesDelCambio.containsAll(contenidoAntesDelCambio)){
                    coleccion.setUltimaFechaCambioDeContenido(LocalDateTime.now());
                }

                //FUNDAMENTAL: Si cambió de contenido, marcar


            }
        });

        coleccionRepository.saveAll(colecciones);
        return null;
    }

    @Override
    public List<ColeccionEstadisticasDTO> informarColecciones(String fechaLimiteActualizacion) {

        LocalDateTime fecha = LocalDateTime.parse(fechaLimiteActualizacion, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss"));

        List<ColeccionEstadisticasDTO> coleccionEstadisticasDTOS = new ArrayList<>();

        List<Coleccion> colecciones = this.coleccionRepository.findByUltimaFechaActualizacionAfter(fecha);
        //tenemos de las colecciones persistidas con los hechos persistidos, pero NO los hechos metamapa

        List<Fuente> fuentesProxy = this.fuenteRepository.findByTipo(TipoDeFuente.PROXY);

        List<Coleccion> coleccionesMetamapa = fuentesProxy.stream().flatMap(f -> f.informarColeccionesMetamapa(normalizador,fechaLimiteActualizacion).stream()).toList();

        colecciones.addAll(coleccionesMetamapa);

        colecciones.forEach(coleccion -> {
            ColeccionEstadisticasDTO coleccionEstadisticasDTO = new ColeccionEstadisticasDTO();
            coleccionEstadisticasDTO.setId(coleccion.getId());
            coleccionEstadisticasDTO.setTitulo(coleccion.getTitulo());
            coleccionEstadisticasDTO.setHechos(
                    coleccion.obtenerHechosSinCurar(null,normalizador).stream().map(HechoEstadisticasDTO::of).toList()
                    //SI ES EXTERNA DEVUELVE LOS HECHOS DE SOLO LA LISTA YA QUE NO TIENE FUENTES PROXY ASOCIADAS
                    //SI ES INTERNA, CONSULTA A FUENTES PROXY ASOCIADAS.
            );
            coleccionEstadisticasDTO.setEliminada(coleccion.getEliminada());

            coleccionEstadisticasDTOS.add(coleccionEstadisticasDTO);
        });


        return coleccionEstadisticasDTOS;

    }
}