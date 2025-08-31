package dds.ar.utn.proxy.models.fuentes.impl;

import dds.ar.utn.proxy.config.FuentesConfig;
import  dds.ar.utn.proxy.models.conversores.IConversorDTOAHecho;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechoServiciosExternosDTO;
import dds.ar.utn.proxy.models.dtos.external.servicioExternos.HechosResponseServiciosExternosDTO;
import dds.ar.utn.proxy.models.entities.Hecho;
import dds.ar.utn.proxy.models.fuentes.IFuenteBase;

import dds.ar.utn.proxy.models.repositories.IHechoRepository;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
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
                    .map(dto -> conversorDTOAHecho.convertirDTOAHecho(dto, instancia.getId(), "API_EXTERNA"))
                    .map(hechoRepository::persistirHecho)
                    .filter(hecho -> !hecho.getEliminado())
                    .filter(Hecho::getModificado);
        } catch (Exception e) {
            log.error("Error en instancia {}: {}", instancia.getId(), e.getMessage());
            return Stream.empty();
        }
    }

    /**
     * Trae TODOS los hechos de la API externa, paginando hasta last_page.
     */
    private List<HechoServiciosExternosDTO> obtenerHechosDeAPI(FuentesConfig.FuenteConfig instancia) {
        List<HechoServiciosExternosDTO> acumulado = new ArrayList<>();
        int page = 1;
        int perPage = 100; // máximo permitido por la API, Creo que se podria pedirle al a API que te lo pase asi no queda tan hardcodeado pero por ahroa lo dejo asi
        boolean hayMas = true;

        while (hayMas) {
            try {
                PaginatedResponse resp = webClient.get()
                        .uri(instancia.getUrl() + "/api/desastres?page=" + page + "&per_page=" + perPage)
                        .headers(headers -> headers.set("Authorization", "Bearer " + instancia.getApiKey()))
                        .retrieve()
                        .bodyToMono(PaginatedResponse.class)
                        .block();

                if (resp == null || resp.getData() == null || resp.getData().isEmpty()) {
                    hayMas = false;
                } else {
                    acumulado.addAll(resp.getData());
                    hayMas = resp.getCurrentPage() < resp.getLastPage();
                    page++;
                }
            } catch (Exception e) {
                log.error("Error consultando página {} en instancia {}: {}", page, instancia.getId(), e.getMessage());
                break;
            }
        }

        return acumulado;
    }

    /**
     * DTO para mapear la respuesta paginada de la API externa.
     */
    public static class PaginatedResponse {
        private int current_page;
        private int last_page;
        @Setter
        @Getter
        private List<HechoServiciosExternosDTO> data;

        // getters y setters
        public int getCurrentPage() { return current_page; }
        public void setCurrentPage(int current_page) { this.current_page = current_page; }

        public int getLastPage() { return last_page; }
        public void setLastPage(int last_page) { this.last_page = last_page; }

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
