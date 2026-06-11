package viajes_backend.integrations.newblue;

import viajes_backend.dto.TravelResponse;

import java.util.List;

public interface NewblueClient {
    List<TravelResponse> fetchNewblueTravels(String destination, Double maxPrice);
}
