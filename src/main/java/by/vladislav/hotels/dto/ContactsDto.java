package by.vladislav.hotels.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ContactsDto(
    @NotBlank
    @Schema(example = "+375 17 309-80-00")
    String phone,

    @Email
    @Schema(example = "doubletreeminsk.info@hilton.com")
    String email
) {}
