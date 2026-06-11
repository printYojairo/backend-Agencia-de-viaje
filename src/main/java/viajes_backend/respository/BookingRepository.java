package viajes_backend.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import viajes_backend.entity.Booking;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, String> {

    List<Booking> findByUserId(String userId);
}
