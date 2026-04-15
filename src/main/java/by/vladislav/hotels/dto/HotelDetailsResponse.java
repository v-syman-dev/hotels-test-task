package by.vladislav.hotels.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Set;

public record HotelDetailsResponse(
    @Schema(example = "1")
    Long id,

    @Schema(example = "DoubleTree by Hilton Minsk")
    String name,

    @Schema(example = "The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...")
    String description,

    @Schema(example = "Hilton")
    String brand,

    AddressDto address,

    ContactsDto contacts,

    ArrivalTimeDto arrivalTime,

    @Schema(example = "[\"Free parking\", \"Free WiFi\", \"Non-smoking rooms\", \"Concierge\", \"On-site restaurant\", \"Fitness center\", \"Pet-friendly rooms\", \"Room service\", \"Business center\", \"Meeting rooms\"]")
    Set<String> amenities
) {}
