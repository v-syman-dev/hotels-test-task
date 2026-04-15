package by.vladislav.hotels.mapper;

import by.vladislav.hotels.dto.AddressDto;
import by.vladislav.hotels.entity.Address;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

  public Address toEntity(AddressDto dto) {
    if (dto == null) {
      return null;
    }
    return Address.builder()
        .houseNumber(dto.houseNumber())
        .street(dto.street().trim())
        .city(dto.city().trim())
        .country(dto.country().trim())
        .postCode(dto.postCode().trim())
        .build();
  }

  public AddressDto toDto(Address address) {
    if (address == null) {
      return null;
    }
    return new AddressDto(
        address.getHouseNumber(),
        address.getStreet(),
        address.getCity(),
        address.getCountry(),
        address.getPostCode());
  }
}