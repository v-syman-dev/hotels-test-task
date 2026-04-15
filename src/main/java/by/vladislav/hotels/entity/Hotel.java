package by.vladislav.hotels.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "hotel")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hotel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(length = 5000)
  private String description;

  @Column(nullable = false)
  private String brand;

  @Embedded
  private Address address;

  @Embedded
  private Contacts contacts;

  @Embedded
  private ArrivalTime arrivalTime;

  @ElementCollection
  @CollectionTable(name = "hotel_amenity", joinColumns = @JoinColumn(name = "hotel_id"))
  @Column(name = "amenity", nullable = false)
  @Builder.Default
  private Set<String> amenities = new LinkedHashSet<>();
}