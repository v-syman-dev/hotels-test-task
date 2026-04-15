package by.vladislav.hotels.mapper;

import by.vladislav.hotels.dto.ContactsDto;
import by.vladislav.hotels.entity.Contacts;
import org.springframework.stereotype.Component;

@Component
public class ContactsMapper {

  public Contacts toEntity(ContactsDto dto) {
    if (dto == null) {
      return null;
    }
    return Contacts.builder()
        .phone(trimToNull(dto.phone()))
        .email(trimToNull(dto.email()))
        .build();
  }

  public ContactsDto toDto(Contacts contacts) {
    if (contacts == null) {
      return null;
    }
    return new ContactsDto(contacts.getPhone(), contacts.getEmail());
  }

  private String trimToNull(String value) {
    if (value == null) {
      return null;
    }
    String trimmed = value.trim();
    return trimmed.isEmpty() ? null : trimmed;
  }
}