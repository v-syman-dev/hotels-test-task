package by.vladislav.hotels.controller;

import by.vladislav.hotels.dto.CreateHotelRequest;
import by.vladislav.hotels.dto.HotelDetailsResponse;
import by.vladislav.hotels.dto.HotelShortResponse;
import by.vladislav.hotels.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view")
@RequiredArgsConstructor
@Tag(name = "Hotels API", description = "Operations for managing hotels")
public class HotelController {

  private final HotelService hotelService;

  @GetMapping("/hotels")
  @Operation(summary = "Get all hotels", description = "Returns list of hotels with short info")
  public ResponseEntity<List<HotelShortResponse>> getHotels() {
    return ResponseEntity.ok(hotelService.getAll());
  }

  @GetMapping("/hotels/{id}")
  @Operation(summary = "Get hotel by id", description = "Returns full details for a single hotel")
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Hotel found", content = @Content(schema = @Schema(implementation = HotelDetailsResponse.class))),
      @ApiResponse(responseCode = "404", description = "Hotel not found")
  })
  public ResponseEntity<HotelDetailsResponse> getHotelById(
      @Parameter(description = "Hotel id", example = "1") @PathVariable Long id) {
    return ResponseEntity.ok(hotelService.getById(id));
  }

  @GetMapping("/search")
  @Operation(summary = "Search hotels", description = "Search by name, brand, city, country and amenities")
  public ResponseEntity<List<HotelShortResponse>> searchHotels(
      @RequestParam(required = false) String name,
      @RequestParam(required = false) String brand,
      @RequestParam(required = false) String city,
      @RequestParam(required = false) String country,
      @RequestParam(required = false) String amenities) {
    return ResponseEntity.ok(hotelService.search(name, brand, city, country, amenities));
  }

  @PostMapping("/hotels")
  @Operation(summary = "Create hotel", description = "Creates a new hotel")
  @ApiResponse(responseCode = "201", description = "Hotel created")
  public ResponseEntity<HotelShortResponse> createHotel(@Valid @RequestBody CreateHotelRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.create(request));
  }

  @PostMapping("/hotels/{id}/amenities")
  @Operation(summary = "Add amenities", description = "Adds amenities to selected hotel")
  @ApiResponse(responseCode = "204", description = "Amenities added")
  public ResponseEntity<String> addAmenities(
      @Parameter(description = "Hotel id", example = "1") @PathVariable Long id,
      @RequestBody List<String> amenities) {
    hotelService.addAmenities(id, amenities);
    return ResponseEntity.ok().body("Amenities added");
  }

  @GetMapping("/histogram/{param}")
  @Operation(summary = "Get histogram", description = "Returns grouped hotels count by parameter")
  public ResponseEntity<Map<String, Long>> getHistogram(
      @Parameter(description = "Allowed values: brand, city, country, amenities", example = "city") @PathVariable String param) {
    return ResponseEntity.ok(hotelService.histogram(param));
  }
}
