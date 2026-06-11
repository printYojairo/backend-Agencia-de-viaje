package viajes_backend.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import viajes_backend.entity.Travel;

import java.util.List;

public interface TravelRepository extends JpaRepository<Travel, String> {

    List<Travel> findByDestinationContainingIgnoreCase(String destination);

    List<Travel> findByFeaturedTrue();
}
