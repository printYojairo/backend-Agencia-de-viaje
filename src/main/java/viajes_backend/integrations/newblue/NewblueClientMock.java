package viajes_backend.integrations.newblue;

import org.springframework.stereotype.Component;
import viajes_backend.dto.TravelResponse;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

//@Component
public class NewblueClientMock implements NewblueClient{

    private final List<TravelResponse> mockData = List.of(
            new TravelResponse(
                    "1",
                    "Viaje a París",
                    "Francia",
                    1200.0,
                    7,
                    "https://images.unsplash.com/photo-1502602898657-3e91760cbb34?w=800",
                    "Disfruta una experiencia inolvidable en París con vuelos, hotel y tours incluidos.",
                    true
            ),
            new TravelResponse(
                    "2",
                    "Aventura en Cusco",
                    "Perú",
                    800.0,
                    5,
                    "https://images.unsplash.com/photo-1502602898657-3e91760cbb34?w=800",
                    "Disfruta una experiencia inolvidable en Cusco con vuelos, hotel y tours incluidos.",
                    true
                    ),
            new TravelResponse(
                    "3",
                    "Tour por Japón",
                    "Japón",
                    2500.0,
                    10,
                    "https://images.unsplash.com/photo-1502602898657-3e91760cbb34?w=800",
                    "Disfruta una experiencia inolvidable en Japón con vuelos, hotel y tours incluidos.",
                    true)
    );


    @Override
    public List<TravelResponse> fetchNewblueTravels(String destination, Double maxPrice) {
        return mockData.stream()
                .filter(t -> destination == null || t.getDestination().toLowerCase().contains(destination.toLowerCase()))
                .filter(t -> maxPrice == null || t.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }
}
