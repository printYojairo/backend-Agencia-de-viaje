package viajes_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import viajes_backend.entity.User;

@Data
@AllArgsConstructor
public class BookingResponse {

    private String id;
    private String travelId;
    private String title;
    private String destination;
    private double price;
    private int travelers;
    private String travelDate;
    private String status;
    private String imageUrl;
    private String userName;
}
