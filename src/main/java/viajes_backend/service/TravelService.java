package viajes_backend.service;

import org.springframework.stereotype.Service;
import viajes_backend.dto.TravelResponse;
import viajes_backend.entity.Travel;
import viajes_backend.respository.TravelRepository;

import java.util.List;

@Service
public class TravelService {

    private final TravelRepository travelRepository;

    public TravelService(TravelRepository travelRepository) {
        this.travelRepository = travelRepository;
    }

    public List<TravelResponse> getAllTravels(String destination, Double maxPrice) {
        List<Travel> travels;

        if (destination != null && !destination.isBlank()) {
            travels = travelRepository.findByDestinationContainingIgnoreCase(destination);
        } else {
            travels = travelRepository.findAll();
        }

        return travels.stream()
                .filter(t -> maxPrice == null || t.getPrice() <= maxPrice)
                .map(this::toResponse)
                .toList();
    }

    public TravelResponse getTravelById(String id) {
        Travel travel = travelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Viaje no encontrado con ID: " + id));

        return toResponse(travel);
    }

    private TravelResponse toResponse(Travel travel) {
        return new TravelResponse(
                travel.getId(),
                travel.getTitle(),
                travel.getDestination(),
                travel.getPrice(),
                travel.getDays(),
                travel.getImageUrl(),
                travel.getDescription(),
                travel.isFeatured()
        );
    }

}
