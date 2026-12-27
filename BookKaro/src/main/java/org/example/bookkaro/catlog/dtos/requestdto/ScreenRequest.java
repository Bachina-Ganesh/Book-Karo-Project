package org.example.bookkaro.catlog.dtos.requestdto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
public class ScreenRequest {

    @NotNull(message = "ScreenName must be required")
    private String screenName;

}
