package org.example.bookkaro.catlog.dtos.mapper;

import org.example.bookkaro.catlog.dtos.requestdto.VenueRequest;
import org.example.bookkaro.catlog.dtos.responsedto.VenueResponse;
import org.example.bookkaro.catlog.entities.Venue;

public class VenueMapper {
    public static VenueResponse mapVenueToVenueResponse(Venue venue) {
        return VenueResponse.builder()
                .id(venue.getId())
                .name(venue.getName())
                .city(venue.getCity())
                .address(venue.getAddress())
                .pinCode(venue.getPinCode())
                .build();
    }

    public static Venue mapVenueRequestToVenue(VenueRequest venueRequest) {
        return Venue.builder().name(venueRequest.getName())
                .city(venueRequest.getCity())
                .address(venueRequest.getAddress())
                .pinCode(venueRequest.getPinCode())
                .build();
    }
}
