package com.example.passify.trip_entry.repository;

import com.example.passify.trip_entry.model.entity.Purpose;
import com.example.passify.trip_entry.model.entity.TripEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface TripEntryRepository extends JpaRepository<TripEntry, Long> {
    List<TripEntry> findByTripId(Long tripId);

    List<TripEntry> findByCountryId(Long countryId);

    List<TripEntry> findByPurpose(Purpose purpose);

    @Query("SELECT te.country.name as countryName, COUNT(te) as visitCount " +
            "FROM TripEntry te GROUP BY te.country.name ORDER BY visitCount DESC")
    List<Map<String, Object>> findMostVisitedCountries();

    boolean existsByCountryId(Long id);

    boolean existsByTripId(Long id);
}