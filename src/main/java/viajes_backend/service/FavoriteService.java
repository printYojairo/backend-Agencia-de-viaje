package viajes_backend.service;

import org.springframework.stereotype.Service;
import viajes_backend.entity.Favorite;
import viajes_backend.respository.FavoriteRepository;

import java.util.List;
import java.util.UUID;

@Service
public class FavoriteService {
    private final FavoriteRepository repository;

    public FavoriteService(FavoriteRepository repository) {
        this.repository = repository;
    }

    public void addFavorite(String userId, String travelId) {

        if (repository.existsByUserIdAndTravelId(userId, travelId)) {
            return;
        }

        Favorite favorite = Favorite.builder()
                .id(UUID.randomUUID().toString())
                .userId(userId)
                .travelId(travelId)
                .build();

        repository.save(favorite);
    }

    public List<Favorite> getUserFavorites(String userId) {
        return repository.findByUserId(userId);
    }

    public void removeFavorite(String userId, String travelId) {
        repository.findByUserId(userId).stream()
                .filter(f -> f.getTravelId().equals(travelId))
                .findFirst()
                .ifPresent(repository::delete);
    }
}
