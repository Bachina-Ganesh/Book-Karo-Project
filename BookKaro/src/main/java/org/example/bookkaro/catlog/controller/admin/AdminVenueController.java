package org.example.bookkaro.catlog.controller.admin;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.example.bookkaro.catlog.dtos.responsedto.VenueResponse;
import org.example.bookkaro.catlog.dtos.requestdto.VenueRequest;
import org.example.bookkaro.catlog.service.AdminVenueService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/venues")
@RequiredArgsConstructor
public class AdminVenueController {

    private final AdminVenueService venueService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VenueResponse createVenue(@Valid @RequestBody VenueRequest venueRequest) {
        return this.venueService.createVenue(venueRequest);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVenue(@Valid @RequestParam @NotNull(message = "VenueName is required") String venueName) {
        this.venueService.deleteVenue(venueName);
    }

    @GetMapping("/{venueName}")
    @ResponseStatus(HttpStatus.OK)
    public VenueResponse getVenue(@Valid @NotBlank(message = "Venue Name is Required") @PathVariable String venueName) {
        return  this.venueService.getVenue(venueName);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<VenueResponse> getVenueList() {
        return this.venueService.getAllVenues();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public VenueResponse updateVenue(@PathVariable Long id, @Valid @RequestBody VenueRequest venueRequest) {
        return this.venueService.updateVenue(id, venueRequest);
    }


}
