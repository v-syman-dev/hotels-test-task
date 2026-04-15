package by.vladislav.hotels.service;

import by.vladislav.hotels.dto.HotelShortResponse;
import by.vladislav.hotels.entity.Hotel;
import by.vladislav.hotels.exception.NotFoundException;
import by.vladislav.hotels.mapper.HotelMapper;
import by.vladislav.hotels.repository.HotelRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

  @Mock
  private HotelRepository hotelRepository;

  @Mock
  private HotelMapper hotelMapper;

  @InjectMocks
  private HotelService hotelService;

  @Test
  void getAll_ShouldReturnListOfHotelShortResponses() {
    Hotel hotel = new Hotel();
    HotelShortResponse response = new HotelShortResponse(null, "name", "desc", "9 Podebi", "+87654567");

    when(hotelRepository.findAll()).thenReturn(List.of(hotel));
    when(hotelMapper.toShortResponse(hotel)).thenReturn(response);

    List<HotelShortResponse> result = hotelService.getAll();

    assertThat(result).hasSize(1).containsExactly(response);
    verify(hotelRepository).findAll();
    verify(hotelMapper).toShortResponse(hotel);
  }

  @Test
  void getById_WhenHotelDoesNotExist_ShouldThrowNotFoundException() {
    Long hotelId = 99L;
    when(hotelRepository.findById(hotelId)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> hotelService.getById(hotelId))
        .isInstanceOf(NotFoundException.class)
        .hasMessageContaining("Hotel with id=99 not found");

    verify(hotelRepository).findById(hotelId);
    verifyNoInteractions(hotelMapper);
  }

  @Test
  void histogram_WithInvalidParameter_ShouldThrowIllegalArgumentException() {
    String invalidParam = "invalid_param";

    assertThatThrownBy(() -> hotelService.histogram(invalidParam))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Unsupported histogram parameter");

    verifyNoInteractions(hotelRepository);
  }

  @Test
  void histogram_WithBrandParameter_ShouldReturnCountMap() {
    when(hotelRepository.countByBrand()).thenReturn(List.of(
        Map.of("key", "Hilton", "count", 5L),
        Map.of("key", "Marriott", "count", 3L)));

    Map<String, Long> result = hotelService.histogram("brand");

    assertThat(result)
        .hasSize(2)
        .containsEntry("Hilton", 5L)
        .containsEntry("Marriott", 3L);

    verify(hotelRepository).countByBrand();
  }
}
