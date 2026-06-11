package viajes_backend.integrations.juniper;

import org.springframework.stereotype.Component;
import viajes_backend.dto.TravelResponse;

import java.util.List;
import java.util.stream.Collectors;

//@Component
public class JuniperClientMock implements JuniperClient{

    private final List<TravelResponse> mockData = List.of(
            new TravelResponse(
                    "10",
                    "Playas del Caribe",
                    "República Dominicana",
                    1500.0,
                    6,
                    "https://images.unsplash.com/photo-1502602898657-3e91760cbb34?w=800",
                    "Disfruta una experiencia inolvidable en las  Playas del Caribe con vuelos, hotel y tours incluidos.",
                    true),
            new TravelResponse(
                    "11",
                    "Crucero Mediterráneo",
                    "España",
                    1700.0,
                    8,
                    "https://images.unsplash.com/photo-1502602898657-3e91760cbb34?w=800",
                    "Disfruta una experiencia inolvidable en el Crucero Mediterraneo con vuelos, hotel y tours incluidos.",
                    true),
            new TravelResponse(
                    "12",
                    "Selva Amazónica",
                    "Brasil",
                    1100.0,
                    7,
                    "https://images.unsplash.com/photo-1502602898657-3e91760cbb34?w=800",
                    "Disfruta una experiencia inolvidable en la Selva Amazónica con vuelos, hotel y tours incluidos.",
                    true)
    );

    @Override
    public List<TravelResponse> fetchJuniperTravels(String destination, Double maxPrice) {
        return mockData.stream()
                .filter(t -> destination == null || t.getDestination().toLowerCase().contains(destination.toLowerCase()))
                .filter(t -> maxPrice == null || t.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }
}
