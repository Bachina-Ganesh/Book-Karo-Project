package org.example.bookkaro.catlog.dtos.requestdto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class VenueRequest {

    @NotNull(message = "Venue name must be required")
    private String name;

    @NotNull(message = "Cit name must be required")
    private String city;

    @NotNull(message = "Address must be required")
    private String address;

    @Min(value = 4000, message = "Minimum value must be 4000")
    @Max(value = 5000, message = "Maximum value must be 5000")
    @NotNull(message = "PinCode is required")
    private Integer pinCode;

}
