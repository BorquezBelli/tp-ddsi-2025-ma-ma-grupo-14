package dds.ar.utn.proxy.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "metamapa")
@Getter @Setter
public class MetamapaExternoConfig {
    private List<Instancia> intancias;

    @Getter @Setter
    public static class Instancia {
        private String url;
        private String id;
    }
}
