package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.codec.support.DefaultClientCodecConfigurer;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class GeoRefService {

    private final WebClient geocodificador;
    private final String url;

    @Autowired
    public GeoRefService(@Value("${geocodificadorServiceUrl}") String url) {
        this.url = url;
        // Agrego esto porq sino no me deja traer listas grandes (municipios x ej)
        ExchangeStrategies strategies = ExchangeStrategies.builder()
                .codecs(configurer -> {
                    DefaultClientCodecConfigurer c = (DefaultClientCodecConfigurer) configurer;
                    c.defaultCodecs().maxInMemorySize(10 * 1024 * 1024); // 10MB
                })
                .build();
        this.geocodificador = WebClient.builder()
                .baseUrl(this.url)
                .exchangeStrategies(strategies)
                .build();
    }

    public List<ProvinciaDTO> obtenerProvincias(){
        return geocodificador.get()
                .uri("/provincias")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<ProvinciaDTO>>() {})
                .block();
    }
    public List<MunicipioDTO> obtenerMunicipios(){
        return geocodificador.get()
                .uri("/municipios")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<MunicipioDTO>>() {})
                .block();
    }
    public List<CiudadDTO> obtenerCiudades(){
        return geocodificador.get()
                .uri("/localidades")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<CiudadDTO>>() {})
                .block();
    }
}
