package viajes_backend.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import viajes_backend.entity.Favorite;

import java.util.List;

public interface FavoriteRepository extends JpaRepository<Favorite, String> {

    List<Favorite> findByUserId(String userId);

    boolean existsByUserIdAndTravelId(String userId, String travelId);
}
