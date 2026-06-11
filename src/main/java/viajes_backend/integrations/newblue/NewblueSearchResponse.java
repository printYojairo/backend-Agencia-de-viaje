package viajes_backend.integrations.newblue;

import lombok.Data;

import java.util.List;

@Data
public class NewblueSearchResponse {

    private List<NewblueTravelItem> results;
}
