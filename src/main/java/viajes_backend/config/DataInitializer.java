package viajes_backend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import viajes_backend.entity.BlogPost;
import viajes_backend.entity.Travel;
import viajes_backend.respository.BlogRepository;
import viajes_backend.respository.TravelRepository;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initTravels(TravelRepository travelRepository) {
        return args -> {
            if (travelRepository.count() == 0) {
                travelRepository.saveAll(List.of(
                        new Travel(
                                "1",
                                "Viaje a París",
                                "Francia",
                                1200.0,
                                7,
                                "https://images.unsplash.com/photo-1502602898657-3e91760cbb34?w=1200",
                                "Disfruta una experiencia inolvidable en París con alojamiento, tours y asesoría personalizada.",
                                true
                        ),
                        new Travel(
                                "2",
                                "Aventura en Cusco",
                                "Perú",
                                800.0,
                                5,
                                "https://images.unsplash.com/photo-1526392060635-9d6019884377?w=1200",
                                "Conoce Cusco, Machu Picchu y la cultura andina en una experiencia organizada de principio a fin.",
                                true
                        ),
                        new Travel(
                                "3",
                                "Tour por Japón",
                                "Japón",
                                2500.0,
                                10,
                                "https://images.unsplash.com/photo-1540959733332-eab4deabeeaf?w=1200",
                                "Explora Tokio, Kioto y Osaka en un viaje lleno de cultura, gastronomía y tecnología.",
                                true
                        )
                ));
            }
        };
    }

    @Bean
    CommandLineRunner initBlog(BlogRepository blogRepository) {
        return args -> {
            if (blogRepository.count() == 0) {
                blogRepository.saveAll(List.of(
                        new BlogPost(
                                "1",
                                "mejores-destinos-2026",
                                "Mejores destinos para viajar en 2026",
                                "Descubre los destinos más recomendados...",
                                "https://images.unsplash.com/photo-1488646953014-85cb44e25828?w=1200",
                                "Consejos",
                                "2026-04-29",
                                "Contenido completo del artículo...",
                                true
                        ),
                        new BlogPost(
                                "2",
                                "primer-viaje-internacional",
                                "Consejos para tu primer viaje internacional",
                                "Aprende a organizar tu primer viaje...",
                                "https://images.unsplash.com/photo-1436491865332-7a61a109cc05?w=1200",
                                "Guías",
                                "2026-04-29",
                                "Contenido completo del artículo...",
                                true
                        )
                ));
            }
        };
    }
}
