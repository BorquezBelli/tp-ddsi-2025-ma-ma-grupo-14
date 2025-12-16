package dds.ar.utn.agregador.services.colecciones.impl;

import dds.ar.utn.agregador.models.dto.externals.outputs.ColeccionEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.ColeccionInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;

import dds.ar.utn.agregador.models.dto.outputs.ColeccionOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoListadoDTO;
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
import dds.ar.utn.agregador.models.repositories.*;

import java.time.LocalDateTime;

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
    private ICategoriaRepository categoriaRepository;

    @Autowired
    private IProvinciaRepository provinciaRepository;

    @Autowired
    private IMunicipioRepository municipioRepository;

    @Autowired
    private ICiudadRepository ciudadRepository;

    @Autowired
    private IServicioEstadisticas servicioEstadisticas;

    @Autowired
    private ICriterioRepository criterioRepository;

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
    public ColeccionOutputDTO findById(String id) {
        return ColeccionOutputDTO.of(coleccionRepository.findColeccionById(id));
        // no tiene sentido ver los datos de una coleccion que sea de una fuente proxy, ya que no podemos editarla
    }

    @Override
    public Void crear(ColeccionInputDTO coleccionInputDTO) {

        CriteriosInputDTO criteriosInputDTO = this.obtenerCriteriosInputDTO(
                coleccionInputDTO.getCategoria(),
                coleccionInputDTO.getCiudad(),
                coleccionInputDTO.getMunicipio(),
                coleccionInputDTO.getProvincia(),
                coleccionInputDTO.getTipoDeOrigen(),
                coleccionInputDTO.getFechaAcontecimientoMinima() != null ?
                        coleccionInputDTO.getFechaAcontecimientoMinima().toString() : null,
                coleccionInputDTO.getFechaAcontecimientoMaxima() != null ?
                        coleccionInputDTO.getFechaAcontecimientoMaxima().toString() : null,
                coleccionInputDTO.getFechaCargaMinima() != null ?
                        coleccionInputDTO.getFechaCargaMinima().toString() : null,
                coleccionInputDTO.getFechaCargaMaxima() != null ?
                        coleccionInputDTO.getFechaCargaMaxima().toString() : null
        );

        List<Criterio> criteriosDePertenencia = this.obtenerCriterios(criteriosInputDTO);

        criterioRepository.saveAll(criteriosDePertenencia);

        final Coleccion coleccion = Coleccion.of(
                coleccionInputDTO.getTitulo(),
                coleccionInputDTO.getDescripcion()
        );

        if (criteriosDePertenencia != null && !criteriosDePertenencia.isEmpty()) {
            coleccion.agregarCriterios(criteriosDePertenencia);
        }

        if(coleccionInputDTO.getFuentes() != null && !coleccionInputDTO.getFuentes().isEmpty()) {
            coleccionInputDTO.getFuentes().forEach(id->{
                coleccion.agregarFuente(fuenteRepository.findFuenteById(id));
            });
        }

        if(coleccionInputDTO.getConsensos() != null && !coleccionInputDTO.getConsensos().isEmpty()) {
            coleccionInputDTO.getConsensos().forEach(consensoStr->{
                Consenso consenso = Consenso.valueOf(consensoStr);
                coleccion.agregarConsenso(consenso);
            });
        }

        coleccion.calcularHechos(hechoRepository.findByEliminado(Boolean.FALSE)); //debemos calcular todos los hechos


        coleccion.setUltimaFechaActualizacion(LocalDateTime.now());
        coleccion.setUltimaFechaCambioDeContenido(LocalDateTime.now());
        coleccion.setEliminada(Boolean.FALSE);


        coleccionRepository.save(coleccion);

        return null;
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
    public List<HechoListadoDTO> navegarColeccion(String id, Long idFuenteProxy ,String idModoDeNavegacion, CriteriosInputDTO filtros) {

        List<Criterio> criteriosFiltro = this.obtenerCriterios(filtros);

        if (!idModoDeNavegacion.matches("(?i)CURADA") && !idModoDeNavegacion.matches("(?i)IRRESTRICTA"))
            throw new ModoDeNavegacionNoEspecificadoException("El modo de navegación no fue especificado correctamente.");

        ModoDeNavegacion tipoDeModoDeNavegacion = ModoDeNavegacion.valueOf(idModoDeNavegacion.toUpperCase());

        IModoDeNavegacion modoDeNavegacion = ModoDeNavegacionConverter.obtenerModoDeNavegacion(tipoDeModoDeNavegacion);

        if( idFuenteProxy != null ) {
            Fuente fuenteProxy = fuenteRepository.findFuenteById(idFuenteProxy);
            if(fuenteProxy == null) {
                throw new FuenteNoExisteException(String.format("No existe la fuente de id %d",idFuenteProxy));
            }
            List<Hecho> hechos = fuenteProxy.navegarColeccionMetamapa(id,modoDeNavegacion,criteriosFiltro,normalizador);
            return hechos.stream().sorted(Comparator.comparing(Hecho::getFechaReporte).reversed()).map(HechoListadoDTO::of).toList();
        }else{
            Coleccion coleccion = coleccionRepository.findColeccionById(id);
            if(coleccion == null) {
                throw new ColeccionNoExisteException(String.format("No existe la colección de id %s",id));
            }
            List <Hecho> hechos = modoDeNavegacion.obtenerHechosAcordeAModo(coleccion,criteriosFiltro,normalizador);
            return hechos.stream().sorted(Comparator.comparing(Hecho::getFechaReporte).reversed()).map(HechoListadoDTO::of).toList();
        }

    }

    @Override
    public Void editar(String id, ColeccionInputDTO coleccionInputDTO) {

        Coleccion coleccion = coleccionRepository.findColeccionById(id);

        Set<Hecho> hechos = hechoRepository.findByEliminado(Boolean.FALSE);

        coleccion.setTitulo(coleccionInputDTO.getTitulo());
        coleccion.setDescripcion(coleccionInputDTO.getDescripcion());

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
                coleccionInputDTO.getCiudad(),
                coleccionInputDTO.getMunicipio(),
                coleccionInputDTO.getProvincia(),
                coleccionInputDTO.getTipoDeOrigen(),
                coleccionInputDTO.getFechaAcontecimientoMinima() != null ?
                        coleccionInputDTO.getFechaAcontecimientoMinima().toString() : null,
                coleccionInputDTO.getFechaAcontecimientoMaxima() != null ?
                        coleccionInputDTO.getFechaAcontecimientoMaxima().toString() : null,
                coleccionInputDTO.getFechaCargaMinima() != null ?
                        coleccionInputDTO.getFechaCargaMinima().toString() : null,
                coleccionInputDTO.getFechaCargaMaxima() != null ?
                        coleccionInputDTO.getFechaCargaMaxima().toString() : null
        );

        List<Criterio> criteriosDePertenencia = this.obtenerCriterios(criteriosInputDTO);

        coleccion.vaciarCriterios();

        criterioRepository.saveAll(criteriosDePertenencia);

        coleccion.agregarCriterios(criteriosDePertenencia);

        coleccion.setUltimaFechaActualizacion(LocalDateTime.now());

        // todo SOLO si tarda mucho editar coleccion, quitar las siguientes tres lineas (puse "todo" para que resalte el mensaje)
        coleccion.vaciar();
        coleccion.calcularHechos(hechos);//LA COLECCION DEBE FIJARSE QUE LA FUENTE ESTÉ EN SU PROPIA LISTA
        coleccion.setUltimaFechaCambioDeContenido(LocalDateTime.now());
        //----------------------------
        coleccionRepository.save(coleccion);

        //Lamentablemente no se hace la verificación de que todos la fuente haya efectivamente sido modificada, se hará solo en el front

        return null;

    }

    @Override
    public CriteriosInputDTO obtenerCriteriosInputDTO(String categoria, String ciudad, String municipio, String provincia,String tipoDeOrigen, String fechaAcontecimientoDesde, String fechaAcontecimientoHasta, String fechaReporteDesde, String fechaReporteHasta) {
        CriteriosInputDTO criteriosInputDTO = new CriteriosInputDTO();

        if(categoria!=null && !categoria.isEmpty())
            criteriosInputDTO.setCategoria(categoria);

        if (ciudad != null  && !ciudad.isEmpty())
            criteriosInputDTO.setCiudad(ciudad);

        if (municipio != null && !municipio.isEmpty())
            criteriosInputDTO.setMunicipio(municipio);

        if (provincia != null && !provincia.isEmpty())
            criteriosInputDTO.setProvincia(provincia);

        if (tipoDeOrigen != null && !tipoDeOrigen.isEmpty())
            criteriosInputDTO.setTipoDeOrigen(tipoDeOrigen);

        if (fechaAcontecimientoDesde != null && !fechaAcontecimientoDesde.isEmpty())
            criteriosInputDTO.setFechaAcontecimientoDesde(fechaAcontecimientoDesde);

        if (fechaAcontecimientoHasta != null   && !fechaAcontecimientoHasta.isEmpty())
            criteriosInputDTO.setFechaAcontecimientoHasta(fechaAcontecimientoHasta);

        if (fechaReporteDesde != null && !fechaReporteDesde.isEmpty())
            criteriosInputDTO.setFechaReporteDesde(fechaReporteDesde);

        if (fechaReporteHasta != null && !fechaReporteHasta.isEmpty())
            criteriosInputDTO.setFechaReporteHasta(fechaReporteHasta);

        return criteriosInputDTO;
    }

    @Override
    public List<MostrarColeccionOutputDTO> findAllDestacadas(){
        return coleccionRepository.find6RandomActivas().stream().map(MostrarColeccionOutputDTO::of).toList();
    }

    private List<Criterio> obtenerCriterios(CriteriosInputDTO criteriosInputDTO){

        List<Criterio> criterios = new ArrayList<Criterio>();

        String nombreCategoria = criteriosInputDTO.getCategoria();
        String nombreCiudad = criteriosInputDTO.getCiudad();
        String nombreMunicipio = criteriosInputDTO.getMunicipio();
        String nombreProvincia = criteriosInputDTO.getProvincia();
        String fechaAcontecimientoDesde = criteriosInputDTO.getFechaAcontecimientoDesde();
        String fechaAcontecimientoHasta = criteriosInputDTO.getFechaAcontecimientoHasta();
        String fechaReporteDesde = criteriosInputDTO.getFechaReporteDesde();
        String fechaReporteHasta = criteriosInputDTO.getFechaReporteHasta();
        String tipoDeOrigen = criteriosInputDTO.getTipoDeOrigen();

        if (nombreCategoria != null && !nombreCategoria.isEmpty()) {
            String claveNormalizada = normalizador.normalizar(nombreCategoria);
            Categoria categoria = Categoria.of(claveNormalizada, nombreCategoria);

            Categoria categoriaPersistida = this.categoriaRepository.findByClave(claveNormalizada)
                    .orElseGet(() -> categoriaRepository.save(categoria));


            criterios.add(CriterioFactory.crearCriterioCategoria(categoriaPersistida));
        }

        if (nombreCiudad != null  && !nombreCiudad.isEmpty()) {
            String clave = normalizador.normalizar(nombreCiudad);
            Ciudad ciudad = Ciudad.of(clave, nombreCiudad);

            Ciudad ciudadPersistida = ciudadRepository.findByClave(clave)
                    .orElseGet(() -> ciudadRepository.save(ciudad));

            criterios.add(CriterioFactory.crearCriterioCiudad(ciudadPersistida));
        }

        if (nombreMunicipio != null   && !nombreMunicipio.isEmpty() ) {
            String clave = normalizador.normalizar(nombreMunicipio);
            Municipio municipio = Municipio.of(clave, nombreMunicipio);

            Municipio municipioPersistido = municipioRepository.findByClave(clave)
                    .orElseGet(() -> municipioRepository.save(municipio));

            criterios.add(CriterioFactory.crearCriterioMunicipio(municipioPersistido));
        }

        if (nombreProvincia != null && !nombreProvincia.isEmpty()) {
            String clave = normalizador.normalizar(nombreProvincia);
            Provincia provincia = Provincia.of(clave, nombreProvincia);

            Provincia provinciaPersistida = provinciaRepository.findByClave(clave)
                    .orElseGet(() -> provinciaRepository.save(provincia));

            criterios.add(CriterioFactory.crearCriterioProvincia(provinciaPersistida));
        }

        if(fechaAcontecimientoDesde!=null && !fechaAcontecimientoDesde.isEmpty())
            criterios.add(CriterioFactory.crearCriterioFechaAcontecimientoDesde(normalizador.normalizarFecha(fechaAcontecimientoDesde)));

        if(fechaAcontecimientoHasta!=null && !fechaAcontecimientoHasta.isEmpty())
            criterios.add(CriterioFactory.crearCriterioFechaAcontecimientoHasta(normalizador.normalizarFecha(fechaAcontecimientoHasta)));

        if(fechaReporteDesde!=null && !fechaReporteDesde.isEmpty())
            criterios.add(CriterioFactory.crearCriterioFechaReporteDesde(normalizador.normalizarFecha(fechaReporteDesde)));

        if(fechaReporteHasta!=null &&  !fechaReporteHasta.isEmpty())
            criterios.add(CriterioFactory.crearCriterioFechaReporteHasta(normalizador.normalizarFecha(fechaReporteHasta)));

        if(tipoDeOrigen!=null && !tipoDeOrigen.isEmpty()){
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

        // todo SOLO si se tarda mucho al editar coleccion, descomentar las lineas (puse "todo" para que resalte el mensaje)

        //    if(coleccion.getUltimaFechaActualizacion().isAfter(LocalDateTime.now().minusHours(1))) { // '1' porque las colecciones se actualizan cada una hora
        //        coleccion.vaciar();
        //        coleccion.calcularHechos(hechos);//LA COLECCION DEBE FIJARSE QUE LA FUENTE ESTÉ EN SU PROPIA LISTA
        //        coleccion.setUltimaFechaCambioDeContenido(LocalDateTime.now());

                // Si se actualizó (consensos, fuentes, etc), cambia el contenido
        //    }else{
                Set<Hecho> contenidoAntesDelCambio = new HashSet<>(coleccion.getHechos());

                coleccion.quitarEliminados(); //al actualizar colecciones quitamos los hechos eliminados

                coleccion.quitarHechos(hechosRecalculablesEnTodasLasColecciones);
                //se quitan los hechos de la coleccion que pertenezcan a "hechosRecalculablesEnTodasLasColecciones"
                coleccion.calcularHechos(hechosRecalculablesEnTodasLasColecciones);//NUEVOS O MODIFICADOS EN REPO // LA COLECCION DEBE FIJARSE QUE LA FUENTE ESTÉ EN SU PROPIA LISTA
                //recalculamos la coleccion
                Set<Hecho> contenidoDespuesDelCambio = new HashSet<>(coleccion.getHechos());

                if (!contenidoAntesDelCambio.equals(contenidoDespuesDelCambio)) {
                    coleccion.setUltimaFechaCambioDeContenido(LocalDateTime.now());
                }

                //FUNDAMENTAL: Si cambió de contenido, marcar


         //   }
        });

        coleccionRepository.saveAll(colecciones);
        return null;
    }

    @Override
    public List<ColeccionEstadisticasDTO> informarColecciones(String fechaLimiteCambioDeContenido) {

        LocalDateTime fecha = normalizador.normalizarFecha(fechaLimiteCambioDeContenido);

        List<ColeccionEstadisticasDTO> coleccionEstadisticasDTOS = new ArrayList<>();

        List<Coleccion> colecciones = this.coleccionRepository.findByUltimaFechaCambioDeContenidoAfter(fecha);
        //tenemos de las colecciones persistidas con los hechos persistidos, pero NO los hechos metamapa

        List<Fuente> fuentesProxy = this.fuenteRepository.findByTipo(TipoDeFuente.PROXY);

        List<Coleccion> coleccionesMetamapa = fuentesProxy.stream().flatMap(f -> f.informarColeccionesMetamapa(normalizador,fechaLimiteCambioDeContenido).stream()).toList();

        colecciones.addAll(coleccionesMetamapa);

        colecciones.forEach(coleccion -> {
            ColeccionEstadisticasDTO coleccionEstadisticasDTO = new ColeccionEstadisticasDTO();
            coleccionEstadisticasDTO.setId(coleccion.getId());
            coleccionEstadisticasDTO.setTitulo(coleccion.getTitulo());
            coleccionEstadisticasDTO.setHechos(
                    coleccion.obtenerHechosSinCurar(new ArrayList<>(),normalizador).stream().map(HechoEstadisticasDTO::of).toList()
                    //SI ES EXTERNA DEVUELVE LOS HECHOS DE SOLO LA LISTA YA QUE NO TIENE FUENTES PROXY ASOCIADAS
                    //SI ES INTERNA, CONSULTA A FUENTES PROXY ASOCIADAS.
            );
            coleccionEstadisticasDTO.setEliminada(coleccion.getEliminada());

            coleccionEstadisticasDTOS.add(coleccionEstadisticasDTO);
        });


        return coleccionEstadisticasDTOS.stream().sorted(Comparator.comparing(ColeccionEstadisticasDTO::getId).reversed()).toList();

    }
}