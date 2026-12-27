package org.example.bookkaro.common.dtos.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@Builder
@Getter
@Setter
public class ErrorResponse {
    private String message;
    private String path;
    private int statusCode;
    private LocalDateTime timestamp;
    private Map<String, String> fieldErrors = new LinkedHashMap<>();
}
