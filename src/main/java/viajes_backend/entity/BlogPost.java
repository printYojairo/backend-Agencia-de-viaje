package viajes_backend.entity;

import jakarta.persistence.*;

import lombok.*;


@Entity
@Table(name = "blog_posts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BlogPost {

    @Id
    private String id;

    @Column(unique = true, nullable = false)
    private String slug;

    private String title;

    @Column(length = 500)
    private String excerpt;

    private String imageUrl;

    private String category;

    private String publishedDate;

    @Column(columnDefinition = "TEXT")
    private String content;

    private boolean published;
}
