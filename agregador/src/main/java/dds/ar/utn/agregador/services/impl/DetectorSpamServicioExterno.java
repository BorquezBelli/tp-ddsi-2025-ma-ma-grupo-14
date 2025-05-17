package dds.ar.utn.agregador.services.impl;

import dds.ar.utn.agregador.services.IDetectorDeSpam;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;
import dds.ar.utn.agregador.models.dto.externals.inputs.SolicitudDeteccionDeSpam;
import dds.ar.utn.agregador.models.dto.externals.inputs.RespuestaDeteccionDeSpam;

public class DetectorSpamServicioExterno implements IDetectorDeSpam {

    private WebClient servicioExterno;
    String pathApiDetectorDeSpam = "";

    public DetectorSpamServicioExterno(WebClient.Builder clientBuilder) {
        this.servicioExterno = clientBuilder.baseUrl(pathApiDetectorDeSpam).build();
    }

    @Override
    public boolean esSpam(String texto){
        if(texto == null)
            return false;
        else{
            try {
                RespuestaDeteccionDeSpam respuesta = servicioExterno
                                .post()
                                .uri("")
                                .contentType(MediaType.APPLICATION_JSON)//indica que la solicitud es un json, gracias grok
                                .bodyValue(new SolicitudDeteccionDeSpam(texto))//crear la clase de Solicitud de deteccion de spam
                                .retrieve()
                                .bodyToMono(RespuestaDeteccionDeSpam.class)//crear la clase de respuesta de deteccion de spam
                                .block();
                return respuesta != null && respuesta.esSpam();
            } catch (Exception e) {
                System.err.println("Hubo un error al llamar a la API detecto de spam: " + e.getMessage());
                return false;
            }
        }

    }
}

