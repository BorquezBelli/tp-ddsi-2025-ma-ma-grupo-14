package dds.ar.utn.agregador.services.hechos.impl;

import dds.ar.utn.agregador.models.dto.externals.outputs.HechoEstadisticasDTO;
import dds.ar.utn.agregador.models.dto.inputs.CriteriosInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;

import dds.ar.utn.agregador.models.dto.outputs.HechoListadoDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoReducidoDTO;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.ProcesoDeConsenso;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.CriterioFactory;
import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import dds.ar.utn.agregador.models.entities.fuentes.TipoDeFuente;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;

import dds.ar.utn.agregador.models.entities.hechos.TipoDeOrigen;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ciudad;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Municipio;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Provincia;
import dds.ar.utn.agregador.models.exceptions.FuenteNoExisteException;
import dds.ar.utn.agregador.models.exceptions.HechoInvalidoException;
import dds.ar.utn.agregador.models.exceptions.SolicitudInvalidaException;
import dds.ar.utn.agregador.models.exceptions.TipoDeOrigenInvalidoException;
import dds.ar.utn.agregador.models.repositories.*;
import dds.ar.utn.agregador.services.hechos.IHechoService;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForConsensoScheduler;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForEstadisticasController;
import dds.ar.utn.agregador.services.hechos.IHechoServiceForHechoScheduler;
import dds.ar.utn.agregador.utils.INormalizador;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;



@Service
public class HechoService implements IHechoService, IHechoServiceForHechoScheduler, IHechoServiceForConsensoScheduler, IHechoServiceForEstadisticasController {

    @Autowired
    private IHechoRepository hechoRepository;

    @Autowired
    private IFuenteRepository fuenteRepository;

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


    public HechoService(
            @Value("${fuenteEstatica.url}") String fuenteEstaticaUrl,
            @Value("${fuenteDinamica.url}") String fuenteDinamicaUrl,
            @Value("${fuenteProxy.url}") String fuenteProxyUrl,
            IHechoRepository hechoRepository,
            IFuenteRepository fuenteRepository,
            INormalizador normalizador
    ) {
        this.hechoRepository = hechoRepository;
        this.fuenteRepository = fuenteRepository;
        this.normalizador = normalizador;

        if(this.fuenteRepository.findByUrl(fuenteEstaticaUrl) == null){
            Fuente fuenteEstatica = Fuente.of(fuenteEstaticaUrl, TipoDeFuente.ESTATICA);
            fuenteRepository.save(fuenteEstatica);
        }

        if(this.fuenteRepository.findByUrl(fuenteDinamicaUrl) == null){
            Fuente fuenteDinamica = Fuente.of(fuenteDinamicaUrl, TipoDeFuente.DINAMICA);
            fuenteRepository.save(fuenteDinamica);
        }

        if(this.fuenteRepository.findByUrl(fuenteProxyUrl) == null){
            Fuente fuenteProxy = Fuente.of(fuenteProxyUrl, TipoDeFuente.PROXY);
            fuenteRepository.save(fuenteProxy);
        }

    }

    @Override
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO) {
        Hecho hecho = hechoRepository.findHechoById(id);
        if (hecho == null)
            throw new HechoInvalidoException(String.format("No se puede etiquetar el hecho %s ", id));

        hecho.agregarEtiqueta(Etiqueta.of(etiquetaOutputDTO.getNombre()));
        hecho.setUltimaFechaActualizacion(LocalDateTime.now()); //se debe poner porque es necesario para saber si se recalcula ent odas las colecciones
        hechoRepository.save(hecho);
    }

    @Transactional
    @Override
    public Void actualizarRepositorio() {
        List<Fuente> fuentes = fuenteRepository.findAll();
        List<Hecho> acumulador = new ArrayList<>();

        // Paso 1: Recolectar todos los hechos de todas las fuentes y todos los IDs únicos
        Set<String> todosLosIds = new HashSet<>();

        for (Fuente fuente : fuentes) {
            Set<Hecho> hechos = fuente.pedirHechosActualizables(normalizador);
            acumulador.addAll(hechos);
            hechos.forEach(hecho -> todosLosIds.add(hecho.getId()));
        }

        // Paso 2: UNA SOLA consulta para traer todos los hechos existentes con esos IDs
        Map<String, Hecho> hechosExistentes = hechoRepository.findAllById(todosLosIds)
                .stream()
                .collect(Collectors.toMap(Hecho::getId, h -> h));

        // Paso 2.5: Optimizar upsert de entidades relacionadas (categorias, provincias, etc.)
        // Recolectar claves únicas y representantes para cada tipo
        Set<String> uniqueCategoriaClaves = new HashSet<>();
        Map<String, Categoria> newCategoriasByClave = new HashMap<>();

        Set<String> uniqueProvinciaClaves = new HashSet<>();
        Map<String, Provincia> newProvinciasByClave = new HashMap<>();

        Set<String> uniqueMunicipioClaves = new HashSet<>();
        Map<String, Municipio> newMunicipiosByClave = new HashMap<>();

        Set<String> uniqueCiudadClaves = new HashSet<>();
        Map<String, Ciudad> newCiudadesByClave = new HashMap<>();

        for (Hecho hecho : acumulador) {
            if (hecho.getCategoria() != null && hecho.getCategoria().getClave() != null) {
                String clave = hecho.getCategoria().getClave();
                uniqueCategoriaClaves.add(clave);
                newCategoriasByClave.putIfAbsent(clave, hecho.getCategoria());
            }

            if (hecho.getProvincia() != null && hecho.getProvincia().getClave() != null) {
                String clave = hecho.getProvincia().getClave();
                uniqueProvinciaClaves.add(clave);
                newProvinciasByClave.putIfAbsent(clave, hecho.getProvincia());
            }

            if (hecho.getMunicipio() != null && hecho.getMunicipio().getClave() != null) {
                String clave = hecho.getMunicipio().getClave();
                uniqueMunicipioClaves.add(clave);
                newMunicipiosByClave.putIfAbsent(clave, hecho.getMunicipio());
            }

            if (hecho.getCiudad() != null && hecho.getCiudad().getClave() != null) {
                String clave = hecho.getCiudad().getClave();
                uniqueCiudadClaves.add(clave);
                newCiudadesByClave.putIfAbsent(clave, hecho.getCiudad());
            }
        }

        // Fetch existentes con consultas IN (una por tipo)
        Map<String, Categoria> existingCategorias = categoriaRepository.findAllByClaveIn(uniqueCategoriaClaves)
                .stream()
                .collect(Collectors.toMap(Categoria::getClave, c -> c));

        Map<String, Provincia> existingProvincias = provinciaRepository.findAllByClaveIn(uniqueProvinciaClaves)
                .stream()
                .collect(Collectors.toMap(Provincia::getClave, p -> p));

        Map<String, Municipio> existingMunicipios = municipioRepository.findAllByClaveIn(uniqueMunicipioClaves)
                .stream()
                .collect(Collectors.toMap(Municipio::getClave, m -> m));

        Map<String, Ciudad> existingCiudades = ciudadRepository.findAllByClaveIn(uniqueCiudadClaves)
                .stream()
                .collect(Collectors.toMap(Ciudad::getClave, ci -> ci));

        // Guardar solo las nuevas (usando representantes)
        List<Categoria> newCategorias = new ArrayList<>();
        for (String clave : newCategoriasByClave.keySet()) {
            if (!existingCategorias.containsKey(clave)) {
                newCategorias.add(newCategoriasByClave.get(clave));
            }
        }
        categoriaRepository.saveAll(newCategorias);

        List<Provincia> newProvincias = new ArrayList<>();
        for (String clave : newProvinciasByClave.keySet()) {
            if (!existingProvincias.containsKey(clave)) {
                newProvincias.add(newProvinciasByClave.get(clave));
            }
        }
        provinciaRepository.saveAll(newProvincias);

        List<Municipio> newMunicipios = new ArrayList<>();
        for (String clave : newMunicipiosByClave.keySet()) {
            if (!existingMunicipios.containsKey(clave)) {
                newMunicipios.add(newMunicipiosByClave.get(clave));
            }
        }
        municipioRepository.saveAll(newMunicipios);

        List<Ciudad> newCiudades = new ArrayList<>();
        for (String clave : newCiudadesByClave.keySet()) {
            if (!existingCiudades.containsKey(clave)) {
                newCiudades.add(newCiudadesByClave.get(clave));
            }
        }
        ciudadRepository.saveAll(newCiudades);

        // Paso 3: Procesar cada hecho recibido (una sola vez)
        for (Hecho hecho : acumulador) {
            Hecho hechoOriginal = hechosExistentes.get(hecho.getId());

            if (hechoOriginal != null) {
                // Hecho ya existe → preservar datos del sistema
                hecho.setEliminado(hechoOriginal.getEliminado());
                hecho.setEtiquetas(hechoOriginal.getEtiquetas());
                hecho.setConsensos(hechoOriginal.getConsensos());
            } else {
                // Hecho nuevo → valores por defecto
                hecho.setEliminado(Boolean.FALSE);
                hecho.setEtiquetas(new HashSet<>());
                hecho.setConsensos(new HashSet<>());
            }

            hecho.setUltimaFechaActualizacion(LocalDateTime.now());
        }

        // Paso 4: Guardar todos los hechos procesados
        hechoRepository.saveAll(acumulador);

        return null;
    }

    @Override
    public HechoOutputDTO buscarHechoDTOPorId(String id, Long idFuenteProxy) {

        Hecho hecho = null;
        if (idFuenteProxy != null) {
            Fuente fuente = fuenteRepository.findFuenteById(idFuenteProxy);
            if (fuente == null)
                throw new FuenteNoExisteException(String.format("No existe la fuente de id %d ", idFuenteProxy));
            hecho = fuente.pedirHechoMetamapa(id, normalizador);
            if (hecho == null)
                throw new HechoInvalidoException(String.format("No existe el hecho de id %s en la fuente %d ", id, idFuenteProxy));
        } else {
            hecho = hechoRepository.findHechoById(id);
            if (hecho == null)
                throw new HechoInvalidoException(String.format("No existe el hecho de id %s", id));
        }
        return HechoOutputDTO.of(hecho);


    }


    @Override
    public List<HechoListadoDTO> buscarTodosLosHechosActuales(CriteriosInputDTO criteriosInputDTO, List<String> consensosNecesariosInput) {

        Set<Criterio> criterios = new HashSet<>(this.obtenerCriterios(criteriosInputDTO));

        Set <Consenso> consensosNecesarios = this.obtenerConsensos(consensosNecesariosInput);

        //BUSCAR TODOS LOS HECHOS DEL REPO
        Set<Hecho> hechosInternos = hechoRepository.findByEliminado(Boolean.FALSE);

        List<Hecho> cumplenCriterios = hechosInternos.stream()
                .filter(hecho -> criterios.stream().allMatch(criterio -> criterio.esCumplidoPor(hecho)))
                .toList();


        List<Hecho> cumplenCriteriosYConsensos = cumplenCriterios.stream()
                .filter(hecho -> hecho.cumpleConsensos(consensosNecesarios))
                .toList();

        // PEDIR A TODAS LAS FUENTES PROXY LOS HECHOS METAMAPA
        List<Fuente> fuentesProxy = fuenteRepository.findByTipo(TipoDeFuente.PROXY);

        Set<Hecho> hechosExternos = new HashSet<>();

        if( criteriosInputDTO.getTipoDeOrigen() == null || TipoDeOrigen.valueOf(criteriosInputDTO.getTipoDeOrigen()).equals(TipoDeOrigen.METAMAPA)){ //FUNDAMENTAL
            hechosExternos.addAll(
                    fuentesProxy.stream()
                        .filter(Objects::nonNull) // Filtra fuentes nulas
                        .flatMap(fuente -> {
                            Set<Hecho> hechos = fuente.pedirHechosMetamapa(normalizador, consensosNecesarios, criterios); // Llamar una sola vez
                            return hechos != null ? hechos.stream() : Stream.empty();
                    })
                    .collect(Collectors.toSet())
            );
        }

        Set<Hecho> todosLosHechos = new HashSet<>(cumplenCriteriosYConsensos); // Copia el primer set

        todosLosHechos.addAll(hechosExternos); // Agrega todos los elementos del segundo set

        return todosLosHechos.stream()
                .sorted(Comparator.comparing(Hecho::getFechaReporte).reversed()) // ordeno por fecha de reporte para que sea más deterministico
                .map(HechoListadoDTO::of)
                .toList();

    }

    @Transactional
    @Override
    public Void actualizarConsensos() {

        List<Fuente> fuentes = fuenteRepository.findAll();

        Set<Hecho> hechos = hechoRepository.findByEliminado(Boolean.FALSE);

        Set <Hecho> hechosAActualizarConsenso = hechos.stream().filter(hecho -> Duration.between(hecho.getUltimaFechaActualizacion(), LocalDateTime.now()).toDays() < 1).collect(Collectors.toSet());
        //chequea si para cada hecho se debe aplicar el algoritmo de consenso

        hechosAActualizarConsenso.forEach(hecho -> {
            ProcesoDeConsenso.aplicarAlgoritmos(normalizador,hecho,fuentes, hechos);
        });

        hechoRepository.saveAll(hechos);

        return null;
    }


    @Override
    public List<HechoEstadisticasDTO> informarHechos(String fechaLimiteActualizacion) {

        LocalDateTime fecha = normalizador.normalizarFecha(fechaLimiteActualizacion);

        Set<Hecho> hechosInternos = hechoRepository.findHechoByUltimaFechaActualizacionAfter(fecha);

        List<Fuente> fuentesProxy = fuenteRepository.findByTipo(TipoDeFuente.PROXY);

        Set<Hecho> hechosExternos = fuentesProxy.stream()
                .filter(Objects::nonNull) // Filtra fuentes nulas
                .flatMap(fuente -> {
                    Set<Hecho> hechos = fuente.pedirHechosMetamapaActualizados(fechaLimiteActualizacion, normalizador); // Llamar una sola vez
                    return hechos != null ? hechos.stream() : Stream.empty();
                })
                .collect(Collectors.toSet());

        Set<Hecho> todosLosHechos = new HashSet<>(hechosInternos); // Copia el primer set
        todosLosHechos.addAll(hechosExternos); // Agrega todos los elementos del segundo set

        return todosLosHechos.stream().sorted(Comparator.comparing(Hecho::getFechaReporte).reversed()).map(HechoEstadisticasDTO::of).toList();

    }


    @Override
    public CriteriosInputDTO obtenerCriteriosInputDTO(String categoria, String ciudad, String municipio, String provincia, String tipoDeOrigen, String fechaAcontecimientoDesde, String fechaAcontecimientoHasta, String fechaReporteDesde, String fechaReporteHasta) {

        CriteriosInputDTO criteriosInputDTO = new CriteriosInputDTO();

        if (categoria != null && !categoria.isEmpty())
            criteriosInputDTO.setCategoria(categoria);

        if (ciudad != null  && !ciudad.isEmpty())
            criteriosInputDTO.setCiudad(ciudad);

        if (municipio != null  && !municipio.isEmpty())
            criteriosInputDTO.setMunicipio(municipio);

        if (provincia != null && !provincia.isEmpty())
            criteriosInputDTO.setProvincia(provincia);

        if (tipoDeOrigen != null  && !tipoDeOrigen.isEmpty())
            criteriosInputDTO.setTipoDeOrigen(tipoDeOrigen);

        if (fechaAcontecimientoDesde != null && !fechaAcontecimientoDesde.isEmpty())
            criteriosInputDTO.setFechaAcontecimientoDesde(fechaAcontecimientoDesde);

        if (fechaAcontecimientoHasta != null && !fechaAcontecimientoHasta.isEmpty())
            criteriosInputDTO.setFechaAcontecimientoHasta(fechaAcontecimientoHasta);

        if (fechaReporteDesde != null && !fechaReporteDesde.isEmpty())
            criteriosInputDTO.setFechaReporteDesde(fechaReporteDesde);

        if (fechaReporteHasta != null && !fechaReporteHasta.isEmpty())
            criteriosInputDTO.setFechaReporteHasta(fechaReporteHasta);

        return criteriosInputDTO;
    }

    @Override
    public List<HechoReducidoDTO> findAllReducidos() {

        Set<Hecho> hechosInternos = hechoRepository.findByEliminado(Boolean.FALSE);


        List<Fuente> fuentesProxy = fuenteRepository.findByTipo(TipoDeFuente.PROXY);

        Set<Hecho> hechosExternos = fuentesProxy.stream()
                .filter(Objects::nonNull) // Filtra fuentes nulas
                .flatMap(fuente -> {
                    Set<Hecho> hechos = fuente.pedirHechosMetamapa(normalizador, new HashSet<>(), new HashSet<>()); // Llamar una sola vez
                    return hechos != null ? hechos.stream() : Stream.empty();
                }).collect(Collectors.toSet());

        Set<Hecho> todosLosHechos = new HashSet<>(hechosInternos); // Copia el primer set

        todosLosHechos.addAll(hechosExternos); // Agrega todos los elementos del segundo set


        List<HechoReducidoDTO> resultado = todosLosHechos.stream()
                .filter(h -> h.getCoordenada().getLatitud() != null && h.getCoordenada().getLongitud() != null)
                .map(HechoReducidoDTO::of)
                .collect(Collectors.toList()); // Materializar en lista para poder barajar


        Collections.shuffle(resultado, new Random(42)); // Sin semilla: new Random()


        return resultado.stream()
                .limit(1000)
                .collect(Collectors.toList());

    }

    @Override
    public List<HechoListadoDTO> findAllDestacados(){
        return hechoRepository.find6RandomActivos().stream().map(HechoListadoDTO::of).toList();
    }

    private List<Criterio> obtenerCriterios(CriteriosInputDTO criteriosInputDTO) {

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
                    .orElseGet(() -> {
                        return this.categoriaRepository.save(categoria);
                    });

            criterios.add(CriterioFactory.crearCriterioCategoria(categoriaPersistida));
        }

        if (nombreCiudad != null  && !nombreCiudad.isEmpty()) {
            String clave = normalizador.normalizar(nombreCiudad);
            Ciudad ciudad = Ciudad.of(clave, nombreCiudad);

            Ciudad ciudadPersistida = ciudadRepository.findByClave(clave)
                    .orElseGet(() -> ciudadRepository.save(ciudad));

            criterios.add(CriterioFactory.crearCriterioCiudad(ciudadPersistida));
        }

        if (nombreMunicipio != null && !nombreMunicipio.isEmpty()) {
            String clave = normalizador.normalizar(nombreMunicipio);
            Municipio municipio = Municipio.of(clave, nombreMunicipio);

            Municipio municipioPersistido = municipioRepository.findByClave(clave)
                    .orElseGet(() -> municipioRepository.save(municipio));

            criterios.add(CriterioFactory.crearCriterioMunicipio(municipioPersistido));
        }

        if (nombreProvincia != null  && !nombreProvincia.isEmpty()) {
            String clave = normalizador.normalizar(nombreProvincia);
            Provincia provincia = Provincia.of(clave, nombreProvincia);

            Provincia provinciaPersistida = provinciaRepository.findByClave(clave)
                    .orElseGet(() -> provinciaRepository.save(provincia));

            criterios.add(CriterioFactory.crearCriterioProvincia(provinciaPersistida));
        }

        if (fechaAcontecimientoDesde != null && !fechaAcontecimientoDesde.isEmpty() )
            criterios.add(CriterioFactory.crearCriterioFechaAcontecimientoDesde(normalizador.normalizarFecha(fechaAcontecimientoDesde)));

        if (fechaAcontecimientoHasta != null && !fechaAcontecimientoHasta.isEmpty() )
            criterios.add(CriterioFactory.crearCriterioFechaAcontecimientoHasta(normalizador.normalizarFecha(fechaAcontecimientoHasta)));

        if (fechaReporteDesde != null  && !fechaReporteDesde.isEmpty() )
            criterios.add(CriterioFactory.crearCriterioFechaReporteDesde(normalizador.normalizarFecha(fechaReporteDesde)));

        if (fechaReporteHasta != null  && !fechaReporteHasta.isEmpty() )
            criterios.add(CriterioFactory.crearCriterioFechaReporteHasta(normalizador.normalizarFecha(fechaReporteHasta)));


        if (tipoDeOrigen != null && !tipoDeOrigen.isEmpty() ) {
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

    private Set<Consenso> obtenerConsensos(List<String> consensosNecesariosInput){

        Set<Consenso> consensos = new HashSet<>();


        if(consensosNecesariosInput!=null && !consensosNecesariosInput.isEmpty()){
            consensos.addAll(consensosNecesariosInput.stream().map(consenso -> {
                Consenso c = Consenso.valueOf(consenso);
                if (c != Consenso.MAYORIASIMPLE && c != Consenso.ABSOLUTA && c != Consenso.MULTIPLESMENCIONES)
                    throw new SolicitudInvalidaException("Los consensos pasados no son válidos");
                return c;
            }).collect(Collectors.toSet()));
        }

        return consensos;
    }


}