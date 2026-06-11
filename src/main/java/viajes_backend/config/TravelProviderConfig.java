package viajes_backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import viajes_backend.integrations.TravelProvider;

@Configuration
public class TravelProviderConfig {

    @Value("${travel.provider:MYSQL}")
    private String provider;

    public TravelProvider getProvider() {
        return TravelProvider.valueOf(provider.toUpperCase());
    }
}
