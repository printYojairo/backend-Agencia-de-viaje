package viajes_backend.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import viajes_backend.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
