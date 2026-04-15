package by.vladislav.hotels.repository;

import by.vladislav.hotels.entity.Hotel;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

public interface HotelRepository extends JpaRepository<Hotel, Long>, JpaSpecificationExecutor<Hotel> {
  @Query("SELECT h.brand as key, COUNT(h) as count FROM Hotel h GROUP BY h.brand")
  List<Map<String, Object>> countByBrand();

  @Query("SELECT a.city as key, COUNT(h) as count FROM Hotel h JOIN h.address a GROUP BY a.city")
  List<Map<String, Object>> countByCity();

  @Query("SELECT a.country as key, COUNT(h) as count FROM Hotel h JOIN h.address a GROUP BY a.country")
  List<Map<String, Object>> countByCountry();
}
