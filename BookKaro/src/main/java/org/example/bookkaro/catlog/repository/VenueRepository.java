package org.example.bookkaro.catlog.repository;

import jakarta.validation.constraints.NotNull;
import org.example.bookkaro.catlog.entities.Venue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VenueRepository extends JpaRepository<Venue, Long> {

    Optional<Venue> findByName(String venueName);
    void deleteByName(String venueName);

    boolean existsVenueByNameIgnoreCase(String name);
}
