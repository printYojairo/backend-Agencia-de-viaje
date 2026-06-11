package viajes_backend.controller;

import org.springframework.web.bind.annotation.*;
import viajes_backend.dto.TravelResponse;
import viajes_backend.service.aggregator.TravelAggregatorService;

import java.util.List;

@RestController
@RequestMapping("/api/travels")
@CrossOrigin("*")
public class TravelController {

    private final TravelAggregatorService aggregatorService;

    public TravelController(TravelAggregatorService aggregatorService) {
        this.aggregatorService = aggregatorService;
    }

    @GetMapping
    public List<TravelResponse> getTravels(
            @RequestParam(required = false) String destination,
            @RequestParam(required = false) Double maxPrice
    ) {
        return aggregatorService.getAllTravels(destination, maxPrice);
    }

    @GetMapping("/{id}")
    public TravelResponse getTravelById(@PathVariable String id) {
        return aggregatorService.getTravelById(id);
    }
}
