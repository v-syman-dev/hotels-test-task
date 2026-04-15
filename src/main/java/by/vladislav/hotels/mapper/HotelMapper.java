package by.vladislav.hotels.mapper;

import by.vladislav.hotels.dto.CreateHotelRequest;
import by.vladislav.hotels.dto.HotelDetailsResponse;
import by.vladislav.hotels.dto.HotelShortResponse;
import by.vladislav.hotels.entity.Hotel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.LinkedHashSet;

@Component
@RequiredArgsConstructor
public class HotelMapper {

  private final AddressMapper addressMapper;
  private final ContactsMapper contactsMapper;
  private final ArrivalTimeMapper arrivalTimeMapper;

  public Hotel toEntity(CreateHotelRequest request) {
    return Hotel.builder()
        .name(request.name().trim())
        .description(trimToNull(request.description()))
        .brand(request.brand().trim())
        .address(addressMapper.toEntity(request.address()))
        .contacts(contactsMapper.toEntity(request.contacts()))
        .arrivalTime(arrivalTimeMapper.toEntity(request.arrivalTime()))
        .build();
  }

  public HotelShortResponse toShortResponse(Hotel hotel) {
    String formattedAddress = formatAddress(hotel);
    String phone = hotel.getContacts() != null ? hotel.getContacts().getPhone() : null;
    return new HotelShortResponse(
        hotel.getId(),
        hotel.getName(),
        hotel.getDescription(),
        formattedAddress,
        phone);
  }

  public HotelDetailsResponse toDetailsResponse(Hotel hotel) {
    return new HotelDetailsResponse(
        hotel.getId(),
        hotel.getName(),
        hotel.getDescription(),
        hotel.getBrand(),
        addressMapper.toDto(hotel.getAddress()),
        contactsMapper.toDto(hotel.getContacts()),
        arrivalTimeMapper.toDto(hotel.getArrivalTime()),
        new LinkedHashSet<>(hotel.getAmenities()));
  }

  private String formatAddress(Hotel hotel) {
    if (hotel.getAddress() == null) {
      return null;
    }
    return "%s %s, %s, %s, %s".formatted(
        safe(hotel.getAddress().getHouseNumber()),
        safe(hotel.getAddress().getStreet()),
        safe(hotel.getAddress().getCity()),
        safe(hotel.getAddress().getPostCode()),
        safe(hotel.getAddress().getCountry())).trim();
  }

  private String trimToNull(String value) {
    if (value == null) {
      return null;
    }
    String trimmed = value.trim();
    return trimmed.isEmpty() ? null : trimmed;
  }

  private String safe(Object value) {
    return value == null ? "" : String.valueOf(value);
  }
}