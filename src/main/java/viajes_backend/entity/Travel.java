package viajes_backend.entity;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Table(name = "travels")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Travel {

    @Id
    private String id;

    private String title;

    private String destination;

    private double price;

    private int days;

    private String imageUrl;

    @Column(length = 1000)
    private String description;

    private boolean featured;

}
