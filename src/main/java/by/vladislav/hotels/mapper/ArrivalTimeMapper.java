package by.vladislav.hotels.mapper;

import by.vladislav.hotels.dto.ArrivalTimeDto;
import by.vladislav.hotels.entity.ArrivalTime;
import org.springframework.stereotype.Component;

@Component
public class ArrivalTimeMapper {

  public ArrivalTime toEntity(ArrivalTimeDto dto) {
    if (dto == null) {
      return null;
    }
    return ArrivalTime.builder()
        .checkIn(trimToNull(dto.checkIn()))
        .checkOut(trimToNull(dto.checkOut()))
        .build();
  }

  public ArrivalTimeDto toDto(ArrivalTime arrivalTime) {
    if (arrivalTime == null) {
      return null;
    }
    return new ArrivalTimeDto(arrivalTime.getCheckIn(), arrivalTime.getCheckOut());
  }

  private String trimToNull(String value) {
    if (value == null) {
      return null;
    }
    String trimmed = value.trim();
    return trimmed.isEmpty() ? null : trimmed;
  }
}