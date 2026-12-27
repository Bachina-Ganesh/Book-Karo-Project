package org.example.bookkaro.catlog.dtos.responsedto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ScreenResponse {
    private Long id;
    private String screenName;
    private VenueResponse venueResponse;
}
