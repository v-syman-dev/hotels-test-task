package by.vladislav.hotels.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateHotelRequest(
    @NotBlank
    @Schema(example = "DoubleTree by Hilton Minsk")
    String name,

    @Schema(example = "The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...", description = "Optional")
    String description,

    @NotBlank
    @Schema(example = "Hilton")
    String brand,

    @NotNull
    @Valid
    AddressDto address,

    @NotNull
    @Valid
    ContactsDto contacts,

    @Valid
    ArrivalTimeDto arrivalTime
) {}
