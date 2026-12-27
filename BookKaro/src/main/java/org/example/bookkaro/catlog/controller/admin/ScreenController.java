package org.example.bookkaro.catlog.controller.admin;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.bookkaro.catlog.dtos.requestdto.ScreenRequest;
import org.example.bookkaro.catlog.dtos.responsedto.ScreenResponse;
import org.example.bookkaro.catlog.service.ScreenService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/screens")
@RequiredArgsConstructor
public class ScreenController {

    private final ScreenService screenService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ScreenResponse createScreen(@Valid @RequestBody ScreenRequest screenRequest, @Valid @RequestParam(name = "venueName") String venueName) {
        return screenService.createScreen(screenRequest, venueName);
    }

    @GetMapping("/{screeName}")
    @ResponseStatus(HttpStatus.OK)
    public ScreenResponse getScreen(@PathVariable String screeName) {
        return screenService.getScreen(screeName);
    }
}
