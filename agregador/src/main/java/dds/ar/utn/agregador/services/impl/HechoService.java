package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.models.dto.externals.inputs.IHechoInputDTOExternal;
import dds.ar.utn.agregador.models.dto.inputs.EtiquetaInputDTO;
import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.dto.externals.inputs.ListaDeHechosInputDTO;
import dds.ar.utn.agregador.models.dto.outputs.HechoOutputDTO;
import dds.ar.utn.agregador.models.repositories.IHechoRepository;
import dds.ar.utn.agregador.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import org.springframework.beans.factory.annotation.Value;

import java.util.ArrayList;
import java.util.List;

@Service
public class HechoService implements IHechoService {

    @Autowired
    private IHechoRepository hechoRepository;

    private WebClient clienteFuenteEstatica;
    private WebClient clienteFuenteDinamica;
    private WebClient clienteFuenteProxy;

    public HechoService(WebClient.Builder clientBuilder,
                        @Value("${fuenteEstatica.port}") int fuenteEstaticaPort,
                        @Value("${fuenteDinamica.port}") int fuenteDinamicaPort,
                        @Value("${fuenteProxy.port}") int fuenteProxyPort) {
        this.clienteFuenteEstatica = clientBuilder.baseUrl("http://localhost:" + fuenteEstaticaPort).build();
        this.clienteFuenteDinamica = clientBuilder.baseUrl("http://localhost:" + fuenteDinamicaPort).build();
        this.clienteFuenteProxy = clientBuilder.baseUrl("http://localhost:" + fuenteProxyPort).build();
    }

    @Override
    public List<HechoOutputDTO> findAll() {
        return List.of();
    }

    public List<IHechoInputDTOExternal> getAllHechosEstatica(){
        return clienteFuenteEstatica
                .get()
                .uri("/api/hechos")
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(ListaDeHechosInputDTO::getHechos)
                .block();
    }

    public List<IHechoInputDTOExternal> getAllHechosDinamica(){
        return clienteFuenteDinamica
                .get()
                .uri("/api/hechos")
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(ListaDeHechosInputDTO::getHechos)
                .block();
    }

    public List<IHechoInputDTOExternal> getAllHechosProxy(){
        return clienteFuenteProxy
                .get()
                .uri("/api/hechos")
                .retrieve()
                .bodyToMono(ListaDeHechosInputDTO.class)
                .map(ListaDeHechosInputDTO::getHechos)
                .block();
    }

    public List<IHechoInputDTOExternal> getAllHechos() {
        List<IHechoInputDTOExternal> hechosEstatica = getAllHechosEstatica();
        List<IHechoInputDTOExternal> hechosDinamica = getAllHechosDinamica();
        List<IHechoInputDTOExternal> hechosProxy = getAllHechosProxy();

        List<IHechoInputDTOExternal> allHechos = new ArrayList<>();
        allHechos.addAll(hechosEstatica);
        allHechos.addAll(hechosDinamica);
        allHechos.addAll(hechosProxy);

        return allHechos;
    }

    public void saveAllHechos(){
        List<IHechoInputDTOExternal> allHechos = getAllHechos();
        hechoRepository.saveAllHechos(allHechos);
    }

    //okey, ya tengo la lista con todos los hechos, ahora, la tengo que guardar en el repositorio

    @Override
    public void etiquetar(String id, EtiquetaInputDTO etiquetaOutputDTO) {

    }

    @Override
    public HechoOutputDTO findById(String id) {
        return null;
    }

    @Override
    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO) {
        return null;
    }

    @Override
    public void eliminar(String id) {

    }

    @Override
    public Mono<Void> actualizarRepositorio() {
        return null;
    }

}
