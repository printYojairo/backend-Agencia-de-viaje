package viajes_backend.controller;

import org.springframework.web.bind.annotation.*;
import viajes_backend.dto.TravelResponse;
import viajes_backend.entity.Favorite;
import viajes_backend.service.FavoriteService;
import viajes_backend.service.TravelService;

import java.util.List;


@RestController
@RequestMapping("/api/favorites")
@CrossOrigin("*")
public class FavoriteController {

    private final FavoriteService service;
    private final TravelService travelService;

    public FavoriteController(FavoriteService service, TravelService travelService) {
        this.service = service;
        this.travelService = travelService;
    }

    @PostMapping
    public void addFavorite(
            @RequestParam String userId,
            @RequestParam String travelId
    ) {
        service.addFavorite(userId, travelId);
    }

    @GetMapping("/{userId}")
    public List<TravelResponse> getFavorites(@PathVariable String userId) {

        List<Favorite> favorites = service.getUserFavorites(userId);

        return favorites.stream()
                .map(f -> travelService.getTravelById(f.getTravelId()))
                .toList();
    }

    @DeleteMapping
    public void removeFavorite(
            @RequestParam String userId,
            @RequestParam String travelId
    ) {
        service.removeFavorite(userId, travelId);
    }
}
