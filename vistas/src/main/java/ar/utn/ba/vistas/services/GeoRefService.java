package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.dto.CiudadDTO;
import ar.utn.ba.vistas.dto.MunicipioDTO;
import ar.utn.ba.vistas.dto.ProvinciaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Arrays;
import java.util.List;

@Service
public class GeoRefService {

    private final WebClient geocodificador;
    private final String url;

    @Autowired
    public GeoRefService(@Value("${geocodificadorServiceUrl}") String url) {
        this.url = url;
        this.geocodificador = WebClient.builder()
                .baseUrl(this.url)
                .build();
    }

    public List<String> nombresProvincias() {

        ProvinciaDTO[] provincias = geocodificador.get()
                .uri("/provincias")
                .retrieve()
                .bodyToMono(ProvinciaDTO[].class)
                .block();

        if (provincias == null)
            return List.of();

        return Arrays.stream(provincias)
                .map(ProvinciaDTO::getNombre)
                .sorted().toList();
    }

    public List<String> nombresMunicipios(String nombreProvincia) {

        if (nombreProvincia == null || nombreProvincia.isBlank())
            return List.of();

        MunicipioDTO[] municipios = geocodificador.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/municipios")
                        .queryParam("provincia", nombreProvincia)
                        .build()
                )
                .retrieve()
                .bodyToMono(MunicipioDTO[].class)
                .block();

        if (municipios == null)
            return List.of();

        return Arrays.stream(municipios)
                .map(MunicipioDTO::getNombre)
                .sorted().toList();
    }

    public List<String> nombresLocalidades(String nombreProvincia, String nombreMunicipio) {

        if (nombreProvincia == null || nombreProvincia.isBlank() ||
                nombreMunicipio == null || nombreMunicipio.isBlank())
            return List.of();

        CiudadDTO[] ciudades = geocodificador.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/localidades")
                        .queryParam("municipio", nombreMunicipio)
                        .build()
                )
                .retrieve()
                .bodyToMono(CiudadDTO[].class)
                .block();

        if (ciudades == null)
            return List.of();

        return Arrays.stream(ciudades)
                .map(CiudadDTO::getNombre)
                .sorted().toList();
    }
}

