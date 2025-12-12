package ar.utn.ba.vistas.services;

import ar.utn.ba.vistas.services.internal.WebApiCallerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;

import java.io.File;
import java.io.IOException;

@Service
public class ServicioEstatico {

    private static final Logger log = LoggerFactory.getLogger(ServicioEstatico.class);
    private final WebClient estaticas;
    private final String url;
    private final WebApiCallerService webApiCallerService;

    public ServicioEstatico(
            WebApiCallerService webApiCallerService,
            @Value("${estaticasServiceUrl}") String url) {
        this.url = url;
        this.estaticas = WebClient.builder().baseUrl(url).build();
        this.webApiCallerService = webApiCallerService;
    }

    public String handleFileUpload(MultipartFile archivo) {

        /*
        MultiValueMap<String, Object> parts = new LinkedMultiValueMap<>();
        parts.add("file", new FileSystemResource(convertMultipartToFile(archivo)));

        return webApiCallerService.postMultipart(url + "/api/hechos/subir-csv", parts, String.class);
        */

        return webApiCallerService.get(url+"/api/hechos/prueba-token", String.class);
       /*
        return estaticas.post()
                .uri(uriBuilder -> uriBuilder
                        .path("api/hechos/subir-csv")
                        .queryParam("file", archivo)
                        .build())
                .retrieve()
                .bodyToMono(String.class)
                .block();
        */
    }

    private File convertMultipartToFile(MultipartFile multipartFile) {
        try {
            File file = File.createTempFile("upload-", multipartFile.getOriginalFilename());
            multipartFile.transferTo(file);
            file.deleteOnExit(); // Se borra al finalizar la JVM
            return file;
        } catch (IOException e) {
            throw new RuntimeException("Error al convertir el archivo multipart", e);
        }
    }

}
