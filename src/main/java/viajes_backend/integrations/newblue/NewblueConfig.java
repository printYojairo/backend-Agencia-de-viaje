package viajes_backend.integrations.newblue;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class NewblueConfig {

    private final NewblueProperties properties;

    public NewblueConfig(NewblueProperties properties) {
        this.properties = properties;
    }

    @Bean
    public WebClient newblueClient() {
        String baseUrl = properties.getBaseUrl();

        if (baseUrl == null || baseUrl.isBlank()) {
            baseUrl = "http://localhost";
        }

        return WebClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("x-api-key", properties.getApiKey() == null ? "" : properties.getApiKey())
                .build();
    }
}
