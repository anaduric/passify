package com.example.passify.trip.repository;

import com.example.passify.trip.model.entity.Status;
import com.example.passify.trip.model.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {
    List<Trip> findByUserId(Long userId);
    List<Trip> findByStatus(Status status);
    List<Trip> findByTitleContainingIgnoreCase(String title);
}