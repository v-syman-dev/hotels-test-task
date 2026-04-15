package by.vladislav.hotels.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record ArrivalTimeDto(
    @Schema(example = "14:00")
    String checkIn,

    @Schema(example = "12:00", description = "Optional")
    String checkOut
) {}
