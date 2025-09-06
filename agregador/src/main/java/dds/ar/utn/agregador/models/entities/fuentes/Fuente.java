package dds.ar.utn.agregador.models.entities.fuentes;

import dds.ar.utn.agregador.models.dto.externals.inputs.HechoInputDTOExternal;
import dds.ar.utn.agregador.models.dto.externals.outputs.ConsensoEvaluado;
import dds.ar.utn.agregador.models.dto.externals.outputs.HechoAEvaluarConsenso;
import dds.ar.utn.agregador.models.dto.externals.outputs.ListaDeConsensosEvaluados;
import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.IModoDeNavegacion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.TipoDeOrigen;
import dds.ar.utn.agregador.models.entities.hechos.contenido.*;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.tipoContenidoMultimedia;
import dds.ar.utn.agregador.models.dto.externals.inputs.ListaDeHechosInputDTO;
import dds.ar.utn.agregador.utils.INormalizador;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name="fuentes")
public class Fuente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="url")
    private String url;

    @Enumerated(EnumType.STRING)
    @Column(name="tipo_de_fuente",nullable = false)
    private TipoDeFuente tipo;

    private WebClient webClient; //no hace falta persistir, se puede generar con el path cada vez que se el ORM lo instancie con el constructor

    // todo preguntar si realmente hace falta hacer un adapter, ya que creo que siempre que conozcamos la url, estaremos acoplados a que sea api rest
    // hace falta persistir las fuentes si o si ya que son conocidas por otros modulos
    // cuando levanto el service por primera vez, busco las url, instancio fuentes y las guardo
    // fijate al principio de hecho service qué dice

    public static Fuente of(Long id, String nombre, String url, String path, TipoDeFuente tipo) {
        return builder()
                .id(id)
                .url(path)
                .tipo(tipo)
                .webClient(WebClient.create(path))//todo -> no se si esto esta bien
                .build();
    }

    public List<Hecho> obtenerHechosDeUnOrigen(Origen origen) {
        String uri = String.format("hechos/%s/%s", origen.getTipo(), origen.getId());
        return webClient.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(ListaDeHechosInputDTO::getHechos)
                .map(listHDTOExt -> listHDTOExt.stream().map(this::generarHecho).toList())
                .block();
    }

    public List<Hecho> obtenerHechosPorTipoDeOrigen(TipoDeOrigen tipo) {

        String uri = String.format("hechos/%s", tipo.toString());
        return webClient.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(ListaDeHechosInputDTO::getHechos)
                .map(listHDTOExt -> listHDTOExt.stream().map(this::generarHecho).toList())
                .block();
        //joaco debe recibir esta peticion pero tiene que internamente no hacer ningun filtrado porque son todos de un mismo origen
    }

    public Hecho obtenerHechoPorId(Long id) {
        String uri = String.format("hechos/%d", id);
        return webClient.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(HechoInputDTOExternal.class)
                .map(this::generarHecho)
                .block();
    }

    public void eliminarHecho(String id) {
        String uri = String.format("hechos/%s", id);
        webClient.delete()
                .uri(uri)
                .retrieve()
                .bodyToMono(Void.class) // Usar Void.class ya que no te interesa el cuerpo de la respuesta
                .subscribe(); // Suscribirte para disparar la operación sin bloquear
    }

    public Set<Hecho> pedirHechosActualizables(INormalizador normalizador) {
            String uri = "hechos/actualizables";
            return webClient.get()
                    .uri(uri)
                    .retrieve()
                    .bodyToMono(ListaDeHechosInputDTO.class)
                    .map(ListaDeHechosInputDTO::getHechos)
                    .map(listHDTOExt -> listHDTOExt.stream().map(hInDTOExt-> this.generarHecho(hInDTOExt,normalizador)).collect(Collectors.toSet()))
                    .block();

    }

    public void enviarResultadosDeEvaluacionDeConsenso(List<ConsensoEvaluado> listaDeEvaluaciones) {

        ListaDeConsensosEvaluados evaluaciones = new ListaDeConsensosEvaluados(listaDeEvaluaciones);

        if (tipo == TipoDeFuente.PROXY) {
            String uri = "hechos/consenso";
            webClient.patch()
                    .uri(uri)
                    .bodyValue(evaluaciones)
                    .retrieve()
                    .bodyToMono(Void.class) // Usar Void.class ya que no te interesa el cuerpo de la respuesta
                    .subscribe(); // Suscribirte para disparar la operación sin bloquear
        }

    }

    public boolean esConsensuado(Hecho hecho) {


        String uri = "hechos/consenso";
        HechoAEvaluarConsenso hechoAEvaluarConsenso = HechoAEvaluarConsenso.of(hecho);

        return Boolean.TRUE.equals(
                webClient.post()
                .uri(uri)
                        .bodyValue(hechoAEvaluarConsenso)
                        .retrieve()
                        .bodyToMono(Boolean.class) // Esperamos un valor booleano (true/false)
                .block()
        ); // Disparamos la operación sin bloquear ni procesar la respuesta
    }

    private Hecho generarHecho(HechoInputDTOExternal hechoInputDTOExternal, INormalizador normalizador) {

        //normalizar nombres de todas las provincias, categorias, etc
        //normalizar fechas? ya vienen normalizadas

        String nombreCategoria = hechoInputDTOExternal.getCategoria();
        Categoria categoria = nombreCategoria != null ?
                Categoria.of(normalizador.normalizar(nombreCategoria),nombreCategoria)
                : null;

        String nombreProvincia = hechoInputDTOExternal.getProvincia();
        Provincia provincia = nombreProvincia != null ?
                Provincia.of(normalizador.normalizar(nombreProvincia),nombreProvincia)
                : null;

        String nombreMunicipio = hechoInputDTOExternal.getMunicipio();
        Municipio municipio = nombreMunicipio != null ?
                Municipio.of(normalizador.normalizar(nombreMunicipio),nombreMunicipio)
                : null;

        String nombreCiudad = hechoInputDTOExternal.getCiudad();
        Ciudad ciudad = nombreCiudad != null ?
                Ciudad.of(normalizador.normalizar(nombreCiudad),nombreCiudad)
                : null;

        Hecho hecho = new Hecho();
        hecho.setId(hechoInputDTOExternal.getId());
        hecho.setTitulo(hechoInputDTOExternal.getTitulo());
        hecho.setDescripcion(hechoInputDTOExternal.getDescripcion());
        hecho.setCategoria(categoria);
        hecho.setCoordenada(Coordenada.of(hechoInputDTOExternal.getLatitud(),hechoInputDTOExternal.getLongitud()));
        hecho.setFechaAcontecimiento(
                LocalDateTime.parse(
                        hechoInputDTOExternal.getFechaAcontecimiento(),
                        DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss")
                )
        );
        hecho.setFechaReporte(
                LocalDateTime.parse(
                        hechoInputDTOExternal.getFechaAcontecimiento(),
                        DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss")
                )
        );
        hecho.setContenidoMultimedia(ContenidoMultimedia.of(tipoContenidoMultimedia.valueOf(hechoInputDTOExternal.getTipoContenidoMultimedia()),hechoInputDTOExternal.getPath()));
        hecho.setTipoDeOrigen(TipoDeOrigen.valueOf(hechoInputDTOExternal.getTipoDeOrigen()));
        hecho.setContribuyente(hechoInputDTOExternal.getContribuyente());
        hecho.setProvincia(provincia);
        hecho.setMunicipio(municipio);
        hecho.setCiudad(ciudad);
        hecho.setFuente(this);

        //LOS METADATOS NO SE MANEJAN ACA
        //LOS MANEJA EL SERVICE, YA QUE SON RESPONSABILIDAD DE ÉL
        //ESTOS SON
            //booleano de eliminado
            //booleano de si se debe recalcular el consenso
            //etiquetas
            //consensos

        return hecho;
    }


    public List<Coleccion> pedirColeccionesMetamapaVacias(){
        if(tipo == TipoDeFuente.PROXY){
            //todo pedir colecciones metamappa SIN HECHOS, solo queremos mostrarlas
        }
        return new ArrayList<>();// ESTA VACIA
    }

    public void eliminarColeccionMetamapa(String id){
        return;
    }

    public List<Hecho> navegarColeccionMetamapa(String id, IModoDeNavegacion modoDeNavegacion, List<Criterio> criteriosFiltro) {
        return null;
    }

    public Hecho pedirHechoMetamapa(String id){
        return null;
    }

    public Set<Hecho> pedirHechosMetamapa(){
        return null;
    }




}
