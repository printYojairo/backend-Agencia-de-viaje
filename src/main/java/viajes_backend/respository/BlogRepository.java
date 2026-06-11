package viajes_backend.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import viajes_backend.entity.BlogPost;

import java.util.List;
import java.util.Optional;

public interface BlogRepository extends JpaRepository<BlogPost, String> {
    Optional<BlogPost> findBySlug(String slug);

    List<BlogPost> findByPublishedTrue();
}
