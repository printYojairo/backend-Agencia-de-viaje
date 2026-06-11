package viajes_backend.integrations.newblue;

import org.springframework.stereotype.Component;
import viajes_backend.dto.TravelResponse;

@Component
public class NewblueMapper {

    public TravelResponse toTravelResponse(NewblueTravelItem item) {
        String title = firstNonEmpty(item.getTitle(), item.getName(), "Paquete Newblue");
        String destination = firstNonEmpty(item.getDestination(), item.getCountry(), "Destino por confirmar");
        String imageUrl = firstNonEmpty(item.getImageUrl(), item.getImage(), "https://via.placeholder.com/400x250");
        String description = firstNonEmpty(item.getDescription(), "Paquete turístico disponible mediante Newblue.");

        int days = item.getDays() > 0 ? item.getDays() : item.getNights() + 1;

        return new TravelResponse(
                "nb-" + item.getId(),
                title,
                destination,
                item.getPrice(),
                days,
                imageUrl,
                description,
                true
        );
    }

    private String firstNonEmpty(String... values) {
        for (String value : values) {
            if (value != null && !value.isBlank()) {
                return value;
            }
        }
        return "";
    }
}
