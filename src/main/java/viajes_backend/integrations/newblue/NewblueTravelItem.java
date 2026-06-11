package viajes_backend.integrations.newblue;

import lombok.Data;

@Data
public class NewblueTravelItem {

    private String id;
    private String title;
    private String name;
    private String country;
    private String destination;
    private double price;
    private int nights;
    private int days;
    private String image;
    private String imageUrl;
    private String description;
}
