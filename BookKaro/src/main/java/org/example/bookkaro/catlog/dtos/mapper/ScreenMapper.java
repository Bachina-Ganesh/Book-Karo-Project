package org.example.bookkaro.catlog.dtos.mapper;

import org.example.bookkaro.catlog.dtos.requestdto.ScreenRequest;
import org.example.bookkaro.catlog.dtos.responsedto.ScreenResponse;
import org.example.bookkaro.catlog.entities.Screen;

public class ScreenMapper {

    public static Screen mapScreenRequestToScreen(ScreenRequest screenRequest) {
        return Screen.builder()
                .name(screenRequest.getScreenName())
                .build();
    }

    public static ScreenResponse mapScreenToScreenResponse(Screen screen) {
        return ScreenResponse.builder()
                .id(screen.getId())
                .screenName(screen.getName())
                .build();
    }
}
