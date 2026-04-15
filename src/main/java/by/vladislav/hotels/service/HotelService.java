package by.vladislav.hotels.service;

import by.vladislav.hotels.dto.CreateHotelRequest;
import by.vladislav.hotels.dto.HotelDetailsResponse;
import by.vladislav.hotels.dto.HotelShortResponse;
import by.vladislav.hotels.entity.Hotel;
import by.vladislav.hotels.exception.NotFoundException;
import by.vladislav.hotels.mapper.HotelMapper;
import by.vladislav.hotels.repository.HotelRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class HotelService {

  private static final Set<String> HISTOGRAM_PARAMS = Set.of("brand", "city", "country", "amenities");

  private final HotelRepository hotelRepository;
  private final HotelMapper hotelMapper;

  public List<HotelShortResponse> getAll() {
    return hotelRepository.findAll().stream()
        .map(hotelMapper::toShortResponse)
        .toList();
  }

  public HotelDetailsResponse getById(Long id) {
    Hotel hotel = getHotelOrThrow(id);
    return hotelMapper.toDetailsResponse(hotel);
  }

  public List<HotelShortResponse> search(String name, String brand, String city, String country, String amenitiesRaw) {
    Set<String> requestedAmenities = normalizeAmenities(amenitiesRaw);
    Specification<Hotel> specification = searchSpecification(name, brand, city, country);

    return hotelRepository.findAll(specification).stream()
        .filter(hotel -> containsAllAmenitiesIgnoreCase(hotel.getAmenities(), requestedAmenities))
        .map(hotelMapper::toShortResponse)
        .toList();
  }

  @Transactional
  public HotelShortResponse create(CreateHotelRequest request) {
    Hotel hotel = hotelMapper.toEntity(request);
    Hotel saved = hotelRepository.save(hotel);
    return hotelMapper.toShortResponse(saved);
  }

  @Transactional
  public void addAmenities(Long hotelId, List<String> amenities) {
    Hotel hotel = getHotelOrThrow(hotelId);
    if (amenities == null || amenities.isEmpty()) {
      return;
    }

    List<String> normalized = amenities.stream()
        .map(this::normalizeValueForAmenity)
        .filter(value -> value != null && !value.isBlank())
        .toList();
    hotel.getAmenities().addAll(normalized);
    hotelRepository.save(hotel);
  }

  public Map<String, Long> histogram(String parameter) {
    String normalizedParameter = normalizeValue(parameter);
    if (!HISTOGRAM_PARAMS.contains(normalizedParameter)) {
      throw new IllegalArgumentException(
          "Unsupported histogram parameter: %s. Allowed: brand, city, country, amenities".formatted(parameter));
    }

    if ("amenities".equals(normalizedParameter)) {
      List<Hotel> hotels = hotelRepository.findAll();
      return hotels.stream()
          .flatMap(hotel -> hotel.getAmenities().stream())
          .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
    }

    List<Map<String, Object>> results = switch (normalizedParameter) {
      case "brand" -> hotelRepository.countByBrand();
      case "city" -> hotelRepository.countByCity();
      case "country" -> hotelRepository.countByCountry();
      default -> throw new IllegalArgumentException("Unsupported parameter: " + parameter);
    };

    return results.stream()
        .collect(Collectors.toMap(
            row -> row.get("key").toString(),
            row -> (Long) row.get("count"),
            (a, b) -> a,
            LinkedHashMap::new));
  }

  private Specification<Hotel> searchSpecification(String name, String brand, String city, String country) {
    return (root, query, cb) -> {
      Predicate predicate = cb.conjunction();
      String normalizedName = normalizeValue(name);
      String normalizedBrand = normalizeValue(brand);
      String normalizedCity = normalizeValue(city);
      String normalizedCountry = normalizeValue(country);

      if (normalizedName != null) {
        predicate = cb.and(predicate, cb.like(cb.lower(root.get("name")), "%" + normalizedName + "%"));
      }
      if (normalizedBrand != null) {
        predicate = cb.and(predicate, cb.like(cb.lower(root.get("brand")), "%" + normalizedBrand + "%"));
      }
      if (normalizedCity != null) {
        predicate = cb.and(predicate, cb.like(cb.lower(root.get("address").get("city")), "%" + normalizedCity + "%"));
      }
      if (normalizedCountry != null) {
        predicate = cb.and(predicate,
            cb.like(cb.lower(root.get("address").get("country")), "%" + normalizedCountry + "%"));
      }

      return predicate;
    };
  }

  private Set<String> normalizeAmenities(String amenitiesRaw) {
    if (amenitiesRaw == null || amenitiesRaw.isBlank()) {
      return Set.of();
    }
    return Arrays.stream(amenitiesRaw.split(","))
        .map(this::normalizeValue)
        .filter(value -> value != null && !value.isBlank())
        .collect(Collectors.toCollection(LinkedHashSet::new));
  }

  private String normalizeValueForAmenity(String value) {
    if (value == null) {
      return null;
    }
    String trimmed = value.trim();
    return trimmed.isEmpty() ? null : trimmed;
  }

  private boolean containsAllAmenitiesIgnoreCase(Set<String> hotelAmenities, Set<String> requestedAmenities) {
    if (requestedAmenities.isEmpty()) {
      return true;
    }
    Set<String> normalizedHotelAmenities = hotelAmenities.stream()
        .map(this::normalizeValue)
        .filter(value -> value != null && !value.isBlank())
        .collect(Collectors.toSet());
    return normalizedHotelAmenities.containsAll(requestedAmenities);
  }

  private String normalizeValue(String value) {
    if (value == null) {
      return null;
    }
    String trimmed = value.trim();
    if (trimmed.isEmpty()) {
      return null;
    }
    return trimmed.toLowerCase(Locale.ROOT);
  }

  private Hotel getHotelOrThrow(Long id) {
    return hotelRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String.format("Hotel with id=%d not found", id)));
  }
}
