package org.example.bookkaro.catlog.service;

import lombok.RequiredArgsConstructor;
import org.example.bookkaro.catlog.dtos.mapper.ScreenMapper;
import org.example.bookkaro.catlog.dtos.mapper.VenueMapper;
import org.example.bookkaro.catlog.dtos.requestdto.ScreenRequest;
import org.example.bookkaro.catlog.dtos.responsedto.ScreenResponse;
import org.example.bookkaro.catlog.dtos.responsedto.VenueResponse;
import org.example.bookkaro.catlog.entities.Screen;
import org.example.bookkaro.catlog.entities.Venue;
import org.example.bookkaro.catlog.repository.ScreenRepository;
import org.example.bookkaro.catlog.repository.VenueRepository;
import org.example.bookkaro.common.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ScreenService {

    private final ScreenRepository screenRepository;
    private final VenueRepository venueRepository;

    @Transactional
    public ScreenResponse createScreen(ScreenRequest screenRequest, String venueName) {
        Venue venue = this.venueRepository.findByName(venueName).orElseThrow(() -> new ResourceNotFoundException("Venue not found with an name : " + venueName));

        Screen screen = ScreenMapper.mapScreenRequestToScreen(screenRequest);
        screen.setVenue(venue);

        Screen savedScreen = this.screenRepository.save(screen);

        ScreenResponse screenResponse = ScreenMapper.mapScreenToScreenResponse(savedScreen);
        VenueResponse venueResponse = VenueMapper.mapVenueToVenueResponse(venue);
        screenResponse.setVenueResponse(venueResponse);
        return screenResponse;
    }

    @Transactional(readOnly = true)
    public ScreenResponse getScreen(String screenName) {
        Screen screen = this.screenRepository.findByName(screenName).orElseThrow(() -> new ResourceNotFoundException("Screen not found with name : " + screenName));
        Venue venue = screen.getVenue();

        ScreenResponse screenResponse = ScreenMapper.mapScreenToScreenResponse(screen);
        VenueResponse venueResponse = VenueMapper.mapVenueToVenueResponse(venue);
        screenResponse.setVenueResponse(venueResponse);
        return screenResponse;
    }


}
