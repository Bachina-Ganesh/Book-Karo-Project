package org.example.bookkaro.catlog.controller.admin;

import org.example.bookkaro.catlog.dtos.requestdto.VenueRequest;
import org.example.bookkaro.catlog.dtos.responsedto.VenueResponse;
import org.example.bookkaro.catlog.service.AdminVenueService;
import org.example.bookkaro.common.exceptions.DuplicatedResourceFoundException;
import org.example.bookkaro.common.exceptions.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.mockito.Captor;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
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

    @Test
    void deleteVenue_ShouldReturn204() throws Exception {
        Mockito.doNothing().when(adminVenueService).deleteVenue(Mockito.any(String.class));

        mockMvc.perform(delete("/admin/venues")
                        .param("venueName", "PVR Mall")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .header("X-Admin-Key", "Book-Karo")
        ).andExpect(status().isNoContent());

        Mockito.verify(adminVenueService, Mockito.times(1)).deleteVenue(Mockito.any(String.class));
    }

    @Test
    void deleteVenue_ShouldReturn404() throws Exception {
        String venueName = "PVR Mall";
        Mockito.doThrow(new ResourceNotFoundException("Venue not found with a name : "+venueName)).when(adminVenueService).deleteVenue(Mockito.any(String.class));

        mockMvc.perform(delete("/admin/venues")
                .param("venueName", venueName)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .header("X-Admin-Key", "Book-Karo")
                ).andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Venue not found with a name : "+venueName));

        Mockito.verify(adminVenueService, Mockito.times(1)).deleteVenue(Mockito.any(String.class));
    }

    @Test
    void getVenueByName_ShouldReturnVenueWith200() throws Exception {

        VenueResponse venueResponse = VenueResponse.builder()
                .id(1L)
                .name("PVR Mall")
                .city("Chennai")
                .address("Avadi")
                .pinCode(4209)
                .build();

        Mockito.when(adminVenueService.getVenue("PVR Mall")).thenReturn(venueResponse);

        mockMvc.perform(get("/admin/venues/{venueName}", "PVR Mall")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .header("X-Admin-Key", "Book-Karo")
        ).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));

        Mockito.verify(adminVenueService, Mockito.times(1)).getVenue("PVR Mall");
    }

    @Test
    void getVenueByName_ShouldReturn404() throws Exception {
        String venueName = "PVR Mall";
        Mockito.when(adminVenueService.getVenue(venueName)).thenThrow(new ResourceNotFoundException("Venue not found with a name : "+venueName));

        mockMvc.perform(get("/admin/venues/{venueName}", venueName)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .header("X-Admin-Key", "Book-Karo")
        ).andExpect(status().isNotFound());

        Mockito.verify(adminVenueService, Mockito.times(1)).getVenue(venueName);
    }

    @Test
    void updateVenue_ShouldReturn200() throws Exception {
        VenueRequest venueRequest = VenueRequest.builder()
                .name("PVR Mall")
                .city("Chennai")
                .address("Avadi")
                .pinCode(4209)
                .build();

        VenueResponse venueResponse = VenueResponse.builder()
                .id(1L)
                .name("PVR Mall")
                .city("Chennai")
                .address("Avadi")
                .pinCode(4209)
                .build();

        Mockito.when(adminVenueService.updateVenue(Mockito.eq(1L), Mockito.any(VenueRequest.class))).thenReturn(venueResponse);

        mockMvc.perform(put("/admin/venues/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(venueRequest))
                .header("X-Admin-Key", "Book-Karo")
        ).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));

        Mockito.verify(adminVenueService, Mockito.times(1)).updateVenue(Mockito.eq(1L), Mockito.any(VenueRequest.class));
    }


    @Test
    void updateVenue_ShouldReturn404() throws Exception {
        VenueRequest venueRequest = VenueRequest.builder()
                .name("PVR Mall")
                .city("Chennai")
                .address("Avadi")
                .pinCode(4209)
                .build();

        VenueResponse venueResponse = VenueResponse.builder()
                .id(1L)
                .name("PVR Mall")
                .city("Chennai")
                .address("Avadi")
                .pinCode(4209)
                .build();

        Mockito.when(adminVenueService.updateVenue(Mockito.eq(1L), Mockito.any(VenueRequest.class))).thenThrow(new ResourceNotFoundException("Venue not found with an id : "+1L));

        mockMvc.perform(put("/admin/venues/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(venueRequest))
                        .header("X-Admin-Key", "Book-Karo")
                ).andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Venue not found with an id : "+1L));

        Mockito.verify(adminVenueService, Mockito.times(1)).updateVenue(Mockito.eq(1L), Mockito.any(VenueRequest.class));
    }
}
