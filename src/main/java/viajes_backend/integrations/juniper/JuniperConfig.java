package viajes_backend.integrations.juniper;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class JuniperConfig {

    private final JuniperProperties properties;

    public JuniperConfig(JuniperProperties properties) {
        this.properties = properties;
    }

    @Bean
    public WebClient juniperWebClient() {
        String baseUrl = properties.getBaseUrl();

        if (baseUrl == null || baseUrl.isBlank()) {
            baseUrl = "http://localhost";
        }

        return WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }
}
