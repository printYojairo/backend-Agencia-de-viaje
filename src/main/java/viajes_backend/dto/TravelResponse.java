package viajes_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TravelResponse {

    private String id;
    private String title;
    private String destination;
    private double price;
    private int days;
    private String imageUrl;
    private String description;
    private boolean featured;
}
