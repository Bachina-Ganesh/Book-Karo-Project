package org.example.bookkaro.catlog.controller.admin;

import org.example.bookkaro.catlog.dtos.requestdto.VenueRequest;
import org.example.bookkaro.catlog.dtos.responsedto.VenueResponse;
import org.example.bookkaro.catlog.service.AdminVenueService;
import org.example.bookkaro.common.exceptions.DuplicatedResourceFoundException;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AdminVenueController.class)
public class AdminVenueControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    AdminVenueService adminVenueService;


    @Test
    void createVenue_ShouldReturn201() throws Exception {
        VenueRequest venueRequest = VenueRequest.builder()
                .name("Ganesh Theater")
                .city("Chennai")
                .address("Avadi")
                .pinCode(4209)
                .build();

        VenueResponse venueResponse = VenueResponse.builder()
                .id(1L)
                .name(venueRequest.getName())
                .city(venueRequest.getCity())
                .address(venueRequest.getAddress())
                .pinCode(venueRequest.getPinCode())
                .build();

        Mockito.when(adminVenueService.createVenue(Mockito.any(VenueRequest.class))).thenReturn(venueResponse);

        mockMvc.perform(post("/admin/venues")
                        .header("X-Admin-Key", "Book-Karo")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(venueRequest))
        ).andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void createVenue_ShouldReturn409() throws Exception {
        VenueRequest venueRequest = VenueRequest.builder()
                .name("Ganesh Theater")
                .city("Chennai")
                .address("Avadi")
                .pinCode(4209)
                .build();

        Mockito.when(adminVenueService.createVenue(Mockito.any(VenueRequest.class))).thenThrow(new DuplicatedResourceFoundException("Venue with name " + venueRequest.getName() + " already exists"));

        mockMvc.perform(post("/admin/venues")
        .header("X-Admin-Key", "Book-Karo")
                .content(objectMapper.writeValueAsString(venueRequest))
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("Venue with name " + venueRequest.getName() + " already exists"));

        Mockito.verify(adminVenueService, Mockito.times(1)).createVenue(Mockito.any(VenueRequest.class));
    }

    @Test
    void createVenueEmptyName_ShouldReturn400() throws Exception {
        VenueRequest venueRequest = VenueRequest.builder()
                .city("Chennai")
                .address("Avadi")
                .pinCode(4209)
                .build();

        mockMvc.perform(post("/admin/venues")
                .header("X-Admin-Key", "Book-Karo")
                .content(objectMapper.writeValueAsString(venueRequest))
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
        ).andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.name").value("Venue name must be required"));

        Mockito.verify(adminVenueService, Mockito.never()).createVenue(Mockito.any(VenueRequest.class));
    }
}
