package viajes_backend.service.aggregator;

import org.springframework.stereotype.Service;
import viajes_backend.config.TravelProviderConfig;
import viajes_backend.dto.TravelResponse;
import viajes_backend.integrations.TravelProvider;
import viajes_backend.integrations.juniper.JuniperClient;
import viajes_backend.integrations.newblue.NewblueClient;
import viajes_backend.service.TravelService;

import java.util.ArrayList;
import java.util.List;

@Service
public class TravelAggregatorService {

    private final NewblueClient newblueClient;
    private final JuniperClient juniperClient;
    private final TravelService travelService;
    private final TravelProviderConfig providerConfig;

    public TravelAggregatorService(
            NewblueClient newblueClient,
            JuniperClient juniperClient,
            TravelService travelService,
            TravelProviderConfig providerConfig
    ) {
        this.newblueClient = newblueClient;
        this.juniperClient = juniperClient;
        this.travelService = travelService;
        this.providerConfig = providerConfig;
    }

    public List<TravelResponse> getAllTravels(String destination, Double maxPrice) {
        TravelProvider provider = providerConfig.getProvider();

        List<TravelResponse> result = switch (provider) {
            case MYSQL -> travelService.getAllTravels(null, null);

            case NEWBLUE -> newblueClient.fetchNewblueTravels(null, null);

            case JUNIPER -> juniperClient.fetchJuniperTravels(null, null);

            case ALL -> {
                List<TravelResponse> all = new ArrayList<>();
                all.addAll(travelService.getAllTravels(null, null));
                all.addAll(newblueClient.fetchNewblueTravels(null, null));
                all.addAll(juniperClient.fetchJuniperTravels(null, null));
                yield all;
            }
        };

        return result.stream()
                .filter(t -> destination == null || destination.isBlank()
                        || t.getDestination().toLowerCase().contains(destination.toLowerCase()))
                .filter(t -> maxPrice == null || t.getPrice() <= maxPrice)
                .toList();
    }

    public TravelResponse getTravelById(String id) {
        return getAllTravels(null, null)
                .stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Viaje no encontrado con ID: " + id));
    }
}
