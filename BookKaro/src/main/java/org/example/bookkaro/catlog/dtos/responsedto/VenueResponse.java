package org.example.bookkaro.catlog.dtos.responsedto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class VenueResponse {

    private Long id;
    private String name;
    private String city;
    private String address;
    private Integer pinCode;


}
