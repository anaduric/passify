package com.example.passify.travel_alert.repository;

import com.example.passify.travel_alert.model.entity.AlertType;
import com.example.passify.travel_alert.model.entity.Severity;
import com.example.passify.travel_alert.model.entity.TravelAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TravelAlertRepository extends JpaRepository<TravelAlert, Long> {
    List<TravelAlert> findByCountryId(Long countryId);

    List<TravelAlert> findByIsActive(Boolean isActive);

    List<TravelAlert> findBySeverity(Severity severity);

    List<TravelAlert> findByAlertType(AlertType alertType);

    List<TravelAlert> findByIsActiveAndValidUntilBefore(Boolean isActive, LocalDate date);

    boolean existsByCountryId(Long id);
}