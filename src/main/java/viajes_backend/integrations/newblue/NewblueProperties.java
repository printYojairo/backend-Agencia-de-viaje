package viajes_backend.integrations.newblue;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Getter
@Component
public class NewblueProperties {

    @Value("${newblue.api.base-url:}")
    private String baseUrl;

    @Value("${newblue.api.key:}")
    private String apiKey;

    @Value("${newblue.api.username:}")
    private String username;

    @Value("${newblue.api.password:}")
    private String password;

    @Value("${newblue.api.auth-type:API_KEY}")
    private String authType;

    @Value("${newblue.api.token:}")
    private String token;

    public boolean isConfigured() {
        if (baseUrl == null || baseUrl.isBlank()) return false;

        if ("API_KEY".equalsIgnoreCase(authType)) {
            return apiKey != null && !apiKey.isBlank();
        }

        if ("BEARER".equalsIgnoreCase(authType)) {
            return token != null && !token.isBlank();
        }

        if ("BASIC".equalsIgnoreCase(authType)) {
            return username != null && password != null;
        }

        return false;
    }
}
