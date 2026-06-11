package viajes_backend.integrations.juniper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JuniperProperties {

    @Value("${juniper.api.base-url:}")
    private String baseUrl;

    @Value("${juniper.api.username:}")
    private String username;

    @Value("${juniper.api.password:}")
    private String password;

    @Value("${juniper.api.agency-code:}")
    private String agencyCode;

    public String getBaseUrl() {
        return baseUrl;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getAgencyCode() {
        return agencyCode;
    }

    public boolean isConfigured() {
        return baseUrl != null && !baseUrl.isBlank()
                && username != null && !username.isBlank()
                && password != null && !password.isBlank();
    }
}
