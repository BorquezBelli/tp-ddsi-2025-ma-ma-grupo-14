package dds.ar.utn.proxy.models.fuentes.impl;

import dds.ar.utn.proxy.config.FuentesConfig;
import  dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechosResponseServiciosExternosDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.fuentes.IFuenteBase;

import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j //En teoria crea automaticamente un LOG
@Component
public class GestorAPIDesastresNaturales implements IFuenteBase {
    private final WebClient webClient;
    private final IHechoRepository hechoRepository;
    private final FuentesConfig fuentesConfig;

    @Autowired
    private IConversorDTOAHecho conversorDTOAHecho;


    public GestorAPIDesastresNaturales(
            WebClient.Builder webClientBuilder,
            IHechoRepository hechoRepository,
            FuentesConfig fuentesConfig) {

        this.fuentesConfig = fuentesConfig;
        this.webClient = webClientBuilder.build();
        this.hechoRepository = hechoRepository;
    }

    @Override
    public List<Hecho> buscarTodosLosHechos() {
        return fuentesConfig.getFuentes().stream()
                .filter(fuente -> fuente.getTipo().equals("API_EXTERNA"))
                .flatMap(this::procesarInstancia)
                .collect(Collectors.toList());
    }

    private Stream<Hecho> procesarInstancia(FuentesConfig.FuenteConfig instancia) {
        try {
            List<HechoServiciosExternosDTO> hechosDTO = obtenerHechosDeAPI(instancia);
            return hechosDTO.stream()
                    .map(dto -> conversorDTOAHecho.convertirDTOAHecho(dto, instancia.getId(),"API_EXTERNA"))
                    .map(hechoRepository::persistirHecho)
                    .filter(hecho -> !hecho.getEliminado())
                    .filter(Hecho::getModificado)
                    .peek(hecho -> hecho.setModificado(false))//peek busca modificar el HECHO y no la LISTA;
                    .map(hechoRepository::persistirHecho);
        } catch (Exception e) {
            log.error("Error en instancia {}: {}", instancia.getId(), e.getMessage());
            return Stream.empty();
        }
    }

    private List<HechoServiciosExternosDTO> obtenerHechosDeAPI(FuentesConfig.FuenteConfig instancia) {
        try {
            return webClient.get()
                    .uri(construirUriParaInstancia(instancia))
                    .headers(headers -> headers.set("Authorization", "Bearer " + instancia.getApiKey()))
                    .retrieve()
                    .bodyToMono(HechosResponseServiciosExternosDTO.class)
                    .blockOptional()
                    .map(HechosResponseServiciosExternosDTO::getHechosDTOS)
                    .orElse(Collections.emptyList());
        } catch (Exception e) {
            log.error("Error consultando API: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    private String construirUriParaInstancia (FuentesConfig.FuenteConfig instancia){
        return instancia.getUrl() + "/api/desastres";
    }

    //No me convence pero por el momento lo dejo asi. Cuando tenga mas tiempo pienso una idea mejor
    @Override
    public List<Hecho> buscarTodosLosHechosDe(String tipoDeFuente) {
        if (tipoDeFuente.equals("API_EXTERNA")){
            return this.buscarTodosLosHechos();
        }else return List.of();
    }

    @Override
    public List<Hecho> buscarTodosLosHechosDeLaFuente(String tipoDeFuente, String idFuente) {
        if (tipoDeFuente.equals("API_EXTERNA")) {
            FuentesConfig.FuenteConfig instanciaObtenida = this.buscarFuenteEspecifica(idFuente);
                if (instanciaObtenida != null) { //Este if es simplemente para chequear que encontro la instancia que se busca.
                    return this.procesarInstancia(instanciaObtenida).toList();
                } else {
                    log.error("No existe esa FUENTE de tipo API_EXTERNA");
                    return null;
                }
        }
        return List.of();
    }

    private FuentesConfig.FuenteConfig buscarFuenteEspecifica(String nombreFuente){
        return fuentesConfig.getFuentes().stream().filter(instancia -> instancia.getId().equals(nombreFuente)).findFirst().orElse(null);
    }

}
