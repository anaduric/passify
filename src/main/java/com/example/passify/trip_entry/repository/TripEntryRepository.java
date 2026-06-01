package com.example.passify.trip_entry.repository;

import com.example.passify.trip_entry.model.entity.Purpose;
import com.example.passify.trip_entry.model.entity.TripEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TripEntryRepository extends JpaRepository<TripEntry, Long> {
    List<TripEntry> findByTripId(Long tripId);
    List<TripEntry> findByCountryId(Long countryId);
    List<TripEntry> findByPurpose(Purpose purpose);
}