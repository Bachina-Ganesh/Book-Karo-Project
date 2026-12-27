package org.example.bookkaro.catlog.service;

import lombok.RequiredArgsConstructor;
import org.example.bookkaro.catlog.dtos.mapper.VenueMapper;
import org.example.bookkaro.catlog.dtos.responsedto.VenueResponse;
import org.example.bookkaro.catlog.dtos.requestdto.VenueRequest;
import org.example.bookkaro.catlog.entities.Venue;
import org.example.bookkaro.catlog.repository.VenueRepository;
import org.example.bookkaro.common.exceptions.DuplicatedResourceFoundException;
import org.example.bookkaro.common.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminVenueService {

    private final VenueRepository venueRepository;

    @Transactional
    public VenueResponse createVenue(VenueRequest venueRequest) {
        boolean exists = this.venueRepository.existsVenueByNameIgnoreCase(venueRequest.getName());
        if(exists) {
            throw new DuplicatedResourceFoundException("Venue with name " + venueRequest.getName() + " already exists");
        }

        Venue venue = VenueMapper.mapVenueRequestToVenue(venueRequest);

        Venue savedVenue = this.venueRepository.save(venue);

        return VenueMapper.mapVenueToVenueResponse(savedVenue);
    }

    @Transactional
    public void deleteVenue(String venueName) {
        boolean isExists = this.venueRepository.findByName(venueName).isPresent();
        if (!isExists) {
            throw new ResourceNotFoundException("Venue not found with name : " + venueName);
        }
        this.venueRepository.deleteByName(venueName);
    }

    @Transactional(readOnly = true)
    public VenueResponse getVenue(String venueName) {
        Venue venue = this.venueRepository.findByName(venueName).orElseThrow(() -> new ResourceNotFoundException("Venue not found with name : " + venueName));
        return VenueMapper.mapVenueToVenueResponse(venue);
    }

    @Transactional(readOnly = true)
    public List<VenueResponse> getAllVenues() {
        List<Venue> allVenues = this.venueRepository.findAll();
        return allVenues.stream().map(VenueMapper::mapVenueToVenueResponse).toList();
    }

}
