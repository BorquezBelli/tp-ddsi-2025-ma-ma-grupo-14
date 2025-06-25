package dds.ar.utn.proxy.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "fuentes")
@Getter @Setter
public class FuentesConfig {
    private List<FuenteConfig> metamapa;
    private List<FuenteConfig> desastres;

    @Getter @Setter
    public static class FuenteConfig {
        private String url;
        private String id;
        private String apiKey;
        private String tipo;
    }
}
