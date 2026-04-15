package by.vladislav.hotels.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
    @Schema(example = "2026-04-15T13:14:47.123456")
    LocalDateTime timestamp,

    @Schema(example = "404")
    int status,

    @Schema(example = "Not Found")
    String error,

    @Schema(example = "Hotel with id=1 not found")
    String message,

    @Schema(example = "/api/v1/hotels/1")
    String path,

    @Schema(description = "Detailed validation errors (if any)")
    List<FieldErrorDto> validationErrors
) {
    public record FieldErrorDto(
        @Schema(example = "name")
        String field,
        @Schema(example = "must not be blank")
        String message
    ) {}
}
