package org.example.bookkaro.catlog.entities;

import jakarta.persistence.*;
import lombok.*;
import org.example.bookkaro.common.entities.AdminBaseEntity;

@Entity
@Table(name = "screens",
uniqueConstraints = {
        @UniqueConstraint(name = "UK_screen_name",
                columnNames = {"screen_name"}
        )
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Screen extends AdminBaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "screen_name", length = 100, nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "venue_id")
    private Venue venue;

}
