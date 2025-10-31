package dds.ar.utn.agregador.models.entities.fuentes;

import dds.ar.utn.agregador.models.dto.externals.inputs.*;
import dds.ar.utn.agregador.models.dto.externals.outputs.HechoAEvaluarConsenso;
import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.colecciones.modoDeNavegacion.IModoDeNavegacion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.TipoDeOrigen;
import dds.ar.utn.agregador.models.entities.hechos.contenido.*;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.ContenidoMultimedia;
import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.tipoContenidoMultimedia;
import dds.ar.utn.agregador.utils.INormalizador;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriComponentsBuilder;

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

    @Transient
    private WebClient webClient; //no hace falta persistir, se puede generar con el path cada vez que se el ORM lo instancie con el constructor

    // hace falta persistir las fuentes si o si ya que son conocidas por otras clases modulos
    // cuando levanto el service por primera vez, busco las url, instancio fuentes y las guardo
    // fijate al principio de hecho service qué dice

    public static Fuente of( String url, TipoDeFuente tipo) {
        return builder()
                .url(url)
                .tipo(tipo)
                .webClient(WebClient.create(url))//todo -> no se si esto esta bien
                .build();
    }


    public void eliminarHecho(String id) {
        webClient.delete()
                .uri("hechos/{id}",id)
                .retrieve()
                .bodyToMono(Void.class) // Usar Void.class ya que no te interesa el cuerpo de la respuesta
                .subscribe(); // Suscribirte para disparar la operación sin bloquear
    }

    public Set<Hecho> pedirHechosActualizables(INormalizador normalizador) {
        return webClient.get()
                    .uri("hechos/actualizables")
                    .retrieve()
                    .bodyToMono(ListaDeHechosInputDTO.class)
                    .map(ListaDeHechosInputDTO::getHechos)
                    .map(listHDTOExt -> listHDTOExt.stream().map(hInDTOExt-> this.generarHecho(hInDTOExt,normalizador)).collect(Collectors.toSet()))
                    .block();
    }

    public Boolean esConsensuado(Hecho hecho) {
        HechoAEvaluarConsenso hechoAEvaluarConsenso = HechoAEvaluarConsenso.of(hecho);
        return Boolean.TRUE.equals(
                webClient.post()
                .uri("hechos/consenso")
                        .bodyValue(hechoAEvaluarConsenso)
                        .retrieve()
                        .bodyToMono(Boolean.class) // Esperamos un valor booleano (true/false)
                .block()
        );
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

        hecho.setMultimedia(
                hechoInputDTOExternal.getContenidoMultimediaDTOExternalList().stream().map(
                        contMultiExt ->{
                            return ContenidoMultimedia.of(
                                    tipoContenidoMultimedia.valueOf(contMultiExt.getTipoContenidoMultimedia()),
                                    contMultiExt.getPath()
                            );
                        }
                ).collect(Collectors.toSet())
        );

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
            return webClient.get()
                    .uri("/coleccionesVacias")
                    .retrieve()
                    .bodyToMono(ListaDeColeccionesMetamapaVaciasInputDTOExt.class)
                    .map(
                            coleccionMetamapaVaciaInputDTOExt->{
                        return coleccionMetamapaVaciaInputDTOExt.getColeccionesMetamapa().stream().map(
                               coleccionMetamapa->{
                                   Coleccion coleccion = Coleccion.of(
                                           coleccionMetamapa.getTitulo(),
                                           coleccionMetamapa.getDescripcion()
                                   );
                                   coleccion.setId(coleccionMetamapa.getId());
                                   coleccion.setFuenteProxyDeOrigen(this);
                                   return coleccion;
                               }
                        ).toList();
                        }
                    )
                    .block();
        }
        return new ArrayList<>();// ESTA VACIA
    }

    public List<Coleccion> informarColeccionesMetamapa(INormalizador normalizador, String fecha){
        if(tipo == TipoDeFuente.PROXY){
            return webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/colecciones/cambioDeContenido")
                            .queryParam("fecha",fecha)
                            .build())
                    .retrieve()
                    .bodyToMono(ListaDeColeccionesMetamapaInputDTOExt.class)
                    .map(
                            listaDeColeccionesMetamapaInputDTOExt->{
                                return listaDeColeccionesMetamapaInputDTOExt.getColeccionesMetamapa().stream().map(
                                        coleccionMetamapa->{

                                            Coleccion coleccion = Coleccion.of(
                                                    coleccionMetamapa.getTitulo(),
                                                    coleccionMetamapa.getDescripcion()
                                            );
                                            coleccion.setId(coleccionMetamapa.getId());
                                            coleccion.setEliminada(Boolean.FALSE);

                                            coleccion.setHechos(
                                                    coleccionMetamapa.getHechos().stream().map(
                                                            hInputDTOExt-> this.generarHecho(hInputDTOExt,normalizador)
                                                    ).collect(Collectors.toSet())
                                            );
                                            return coleccion;
                                        }
                                ).toList();
                            }
                    )
                    .block();
        }
        return new ArrayList<>();// ESTA VACIA
    }


    public void eliminarColeccionMetamapa(String id){
        if(tipo == TipoDeFuente.PROXY){
            webClient.delete()
                    .uri("colecciones/{id}",id)
                    .retrieve()
                    .bodyToMono(Void.class) // Usar Void.class ya que no te interesa el cuerpo de la respuesta
                    .subscribe();
        }
    }

    public List<Hecho> navegarColeccionMetamapa(String id, IModoDeNavegacion modoDeNavegacion, List<Criterio> criteriosFiltro,INormalizador normalizador) {
        if(tipo == TipoDeFuente.PROXY){
            return webClient.get()
                    .uri( this.construirUriColeccionMetamapa(id,modoDeNavegacion,criteriosFiltro) )
                    .retrieve()
                    .bodyToMono(ListaDeHechosInputDTO.class)
                    .map(ListaDeHechosInputDTO::getHechos)
                    .map(listHDTOExt -> listHDTOExt.stream().map(hInDTOExt-> this.generarHecho(hInDTOExt,normalizador)).toList())
                    .block();
        }
        return new ArrayList<>();// ESTA VACIA
    }

    public Hecho pedirHechoMetamapa(String id,INormalizador normalizador){
        if(tipo == TipoDeFuente.PROXY){
            return webClient.get()
                    .uri("/hechos/{id}")
                    .retrieve()
                    .bodyToMono(HechoInputDTOExternal.class)
                    .map(hechoInputDTOExternal -> this.generarHecho(hechoInputDTOExternal,normalizador))
                    .block();
        }
        return null;// ESTA VACIA
    }

    public Set<Hecho> pedirHechosMetamapa(INormalizador normalizador,Set<Consenso> consensosNecesarios,Set<Criterio> criterios){
        if(tipo == TipoDeFuente.PROXY){
            return webClient.get()
                    .uri(this.construirUriHechosMetamapa(consensosNecesarios,criterios))
                    .retrieve()
                    .bodyToMono(ListaDeHechosInputDTO.class)
                    .map(ListaDeHechosInputDTO::getHechos)
                    .map(listHDTOExt -> listHDTOExt.stream().map(hInDTOExt-> this.generarHecho(hInDTOExt,normalizador)).collect(Collectors.toSet()))
                    .block();
        }
        return null;// ESTA VACIA
    }

    public Set<Hecho> pedirHechosMetamapaActualizados(String fecha, INormalizador normalizador){
        if(tipo == TipoDeFuente.PROXY){
            return webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/hechos/actualizados")
                            .queryParam("fecha",fecha)
                            .build()
                    )
                    .retrieve()
                    .bodyToMono(ListaDeHechosInputDTO.class)
                    .map(ListaDeHechosInputDTO::getHechos)
                    .map(listHDTOExt -> listHDTOExt.stream().map(hInDTOExt-> this.generarHecho(hInDTOExt,normalizador)).collect(Collectors.toSet()))
                    .block();
        }
        return null;// ESTA VACIA
    }

    private String construirUriColeccionMetamapa(String id,IModoDeNavegacion modoDeNavegacion,List<Criterio>criteriosFiltro) {

        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString("/colecciones/{id}");

        builder.queryParam("modoDeNavegacion",modoDeNavegacion.getQueryParamValue());
        // Iterar sobre los criterios y agregar los query params
        for (Criterio criterio : criteriosFiltro) {
            builder.queryParam(criterio.getQueryParamName(),criterio.getQueryParamValue());
        }

        return builder.buildAndExpand(id).toUriString();

    }

    private String construirUriHechosMetamapa(Set<Consenso> consensosNecesarios, Set<Criterio>criteriosFiltro) {

        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString("/hechos/metamapa");

        for (Criterio criterio : criteriosFiltro) {
            builder.queryParam(criterio.getQueryParamName(),criterio.getQueryParamValue());
        }

        for (Consenso consenso : consensosNecesarios) {
            builder.queryParam("consenso",consenso.toString());
        }

        return builder.buildAndExpand().toUriString();

    }


}
