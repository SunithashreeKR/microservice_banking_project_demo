package com.easybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(
        name = "ErrorResponse",
        description = "Schema to hold error response information"
)
public class ErrorResponseDto {

    @Schema(
            description = "API path invoked by client",
            example = "/api/fetch"
    )
    private String apiPath;

    @Schema(
            description = "HTTP status returned",
            example = "BAD_REQUEST"
    )
    private HttpStatus errorCode;

    @Schema(
            description = "Error message representing what went wrong",
            example = "Mobile number must be 10 digits"
    )
    private String errorMessage;

    @Schema(
            description = "Time when the error occurred",
            example = "2026-03-01T11:30:00"
    )
    private LocalDateTime errorTime;
}