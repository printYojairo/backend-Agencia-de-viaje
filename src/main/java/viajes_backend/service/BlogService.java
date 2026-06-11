package viajes_backend.service;

import org.springframework.stereotype.Service;
import viajes_backend.entity.BlogPost;
import viajes_backend.respository.BlogRepository;

import java.util.List;

@Service
public class BlogService {

    private final BlogRepository blogRepository;

    public BlogService(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    public List<BlogPost> getAllPosts() {
        return blogRepository.findByPublishedTrue();
    }

    public BlogPost getPostBySlug(String slug) {
        return blogRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Post no encontrado"));
    }
}
