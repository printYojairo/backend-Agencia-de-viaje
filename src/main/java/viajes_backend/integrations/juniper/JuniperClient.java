package viajes_backend.integrations.juniper;

import viajes_backend.dto.TravelResponse;

import java.util.List;

public interface JuniperClient {

    List<TravelResponse> fetchJuniperTravels(String destination, Double maxPrice);
}
