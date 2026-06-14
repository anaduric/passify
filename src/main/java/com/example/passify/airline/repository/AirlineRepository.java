package com.example.passify.airline.repository;

import com.example.passify.airline.model.entity.Airline;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AirlineRepository extends JpaRepository<Airline, Long> {
    List<Airline> findByCountryId(Long countryId);

    List<Airline> findByIsActive(Boolean isActive);

    Optional<Airline> findByIataCode(String iataCode);

    boolean existsByCountryId(Long id);
}