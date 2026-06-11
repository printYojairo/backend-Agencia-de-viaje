package viajes_backend.controller;

import org.springframework.web.bind.annotation.*;
import viajes_backend.entity.BlogPost;
import viajes_backend.service.BlogService;

import java.util.List;


@RestController
@RequestMapping("/api/blog")
@CrossOrigin("*")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @GetMapping
    public List<BlogPost> getPosts() {
        return blogService.getAllPosts();
    }

    @GetMapping("/{slug}")
    public BlogPost getPost(@PathVariable String slug) {
        return blogService.getPostBySlug(slug);
    }
}
