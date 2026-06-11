package viajes_backend.integrations.newblue;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import com.fasterxml.jackson.databind.ObjectMapper;
import viajes_backend.dto.TravelResponse;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class NewblueClientImpl implements NewblueClient{

    private final WebClient newblueClient;
    private final NewblueMapper mapper;
    private final NewblueProperties properties;
    private final ObjectMapper objectMapper;

    @Override
    public List<TravelResponse> fetchNewblueTravels(String destination, Double maxPrice) {

        if (!properties.isConfigured()) {
            log.warn("Newblue API no configurada. Usando datos simulados Newblue.");
            return getMockNewblueTravelsFromMapper();
        }

        try {
            log.info("Consumiendo API Newblue... destination={}, maxPrice={}", destination, maxPrice);

            String endpoint = "/api/v1/products"; // ejemplo, luego se ajusta con docs reales

            log.info("Request Newblue → endpoint={}, authType={}, destination={}, maxPrice={}",
                    endpoint,
                    properties.getAuthType(),
                    destination,
                    maxPrice
            );

            WebClient.RequestHeadersSpec<?> request = newblueClient.get()
                    .uri(endpoint)
                    .header("Accept", "application/json")
                    .header("Content-Type", "application/json");

            String response = applyAuth(request)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, clientResponse -> {
                        log.error("Error 4xx en Newblue: {}", clientResponse.statusCode());
                        return clientResponse.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Error cliente: " + body));
                    })
                    .onStatus(HttpStatusCode::is5xxServerError, clientResponse -> {
                        log.error("Error 5xx en Newblue: {}", clientResponse.statusCode());
                        return clientResponse.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Error servidor: " + body));
                    })
                    .bodyToMono(String.class)
                    .retry(2)
                    .timeout(java.time.Duration.ofSeconds(10))
                    .block();

            log.info("Response Newblue recibida. length={}",
                    response != null ? response.length() : 0
            );

            if (response == null || response.isBlank()) {
                return getMockNewblueTravelsFromMapper();
            }

            NewblueSearchResponse data = objectMapper.readValue(response, NewblueSearchResponse.class);

            if (data.getResults() == null) {
                return getMockNewblueTravelsFromMapper();
            }

            return data.getResults()
                    .stream()
                    .map(mapper::toTravelResponse)
                    .toList();

        } catch (Exception e) {
            log.error("Error consumiendo Newblue API: {}", e.getMessage());
            return getMockNewblueTravelsFromMapper();
        }
    }

    private WebClient.RequestHeadersSpec<?> applyAuth(WebClient.RequestHeadersSpec<?> request) {
        String authType = properties.getAuthType();

        if ("API_KEY".equalsIgnoreCase(authType)) {
            return request.header("x-api-key", properties.getApiKey());
        }

        if ("BEARER".equalsIgnoreCase(authType)) {
            return request.header("Authorization", "Bearer " + properties.getToken());
        }

        if ("BASIC".equalsIgnoreCase(authType)) {
            return request.headers(headers ->
                    headers.setBasicAuth(properties.getUsername(), properties.getPassword())
            );
        }

        return request;
    }

    private List<TravelResponse> getMockNewblueTravelsFromMapper() {
        NewblueSearchResponse data = new NewblueSearchResponse();

        data.setResults(List.of(
                buildMockItem("1", "Cancún Premium", "México", 1300, 5),
                buildMockItem("2", "Europa Clásica", "Europa", 2600, 10)
        ));

        return data.getResults()
                .stream()
                .map(mapper::toTravelResponse)
                .toList();
    }

    private NewblueTravelItem buildMockItem(
            String id,
            String title,
            String destination,
            double price,
            int days
    ) {
        NewblueTravelItem item = new NewblueTravelItem();
        item.setId(id);
        item.setTitle(title);
        item.setDestination(destination);
        item.setPrice(price);
        item.setDays(days);
        item.setImageUrl("https://images.unsplash.com/photo-1507525428034-b723cf961d3e");
        item.setDescription("Paquete simulado desde Newblue");
        return item;
    }
}
