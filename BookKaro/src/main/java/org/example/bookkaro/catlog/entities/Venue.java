package org.example.bookkaro.catlog.entities;

import jakarta.persistence.*;
import lombok.*;
import org.example.bookkaro.common.entities.AdminBaseEntity;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "venues",
uniqueConstraints = {
        @UniqueConstraint(
                name = "UK_venue_name_city_address_pincode",
                columnNames = {"name", "city", "address", "pinCode"}
        )
})
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Venue extends AdminBaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false, length = 100)
    private String address;

    @Column(nullable = false)
    private Integer pinCode;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "venue")
    private Set<Screen> screens = new HashSet<>();

}
