package viajes_backend.integrations.juniper;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import viajes_backend.dto.TravelResponse;

import java.util.List;

@Slf4j
@Component
public class JuniperClientImpl implements JuniperClient{

    private final WebClient juniperWebClient;
    private final JuniperProperties properties;

    public JuniperClientImpl(WebClient juniperWebClient, JuniperProperties properties) {
        this.juniperWebClient = juniperWebClient;
        this.properties = properties;
    }

    @Override
    public List<TravelResponse> fetchJuniperTravels(String destination, Double maxPrice) {

        if (!properties.isConfigured()) {
            log.warn("Juniper/NEXT API no configurada. Revisa juniper.api.base-url, username y password");
            return List.of();
        }

        try {
            log.info("Consumiendo API Juniper/NEXT... destination={}, maxPrice={}", destination, maxPrice);

            /*
             * IMPORTANTE:
             * Juniper trabaja principalmente con XML.
             * Por ahora dejamos la estructura preparada.
             * Cuando W2M entregue credenciales y ejemplos reales,
             * aquí construiremos el XML request de disponibilidad.
             */

            return List.of();

        } catch (Exception e) {
            log.error("Error consumiendo Juniper/NEXT API: {}", e.getMessage());
            return List.of();
        }
    }
}
