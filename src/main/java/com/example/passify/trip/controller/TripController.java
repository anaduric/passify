package com.example.passify.trip.controller;

import com.example.passify.trip.model.dto.TripRequest;
import com.example.passify.trip.model.dto.TripResponse;
import com.example.passify.trip.model.entity.Status;
import com.example.passify.trip.service.TripService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    @Autowired
    private TripService tripService;

    @GetMapping
    public ResponseEntity<List<TripResponse>> getAllTrips(@RequestParam(required = false) Status status, @RequestParam(required = false) Long userId, Pageable pageable) {
        if (userId != null && status != null) {
            return ResponseEntity.ok(tripService.getTripsByUserAndStatus(userId, status, pageable));
        }
        if (status != null) {
            return ResponseEntity.ok(tripService.getTripsByStatus(status, pageable));
        }
        return ResponseEntity.ok(tripService.getAllTrips(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TripResponse> getTripById(@PathVariable Long id) {
        return ResponseEntity.ok(tripService.getTripById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TripResponse>> getTripsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(tripService.getTripsByUser(userId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<TripResponse>> searchTrips(@RequestParam String title) {
        return ResponseEntity.ok(tripService.searchTrips(title));
    }

    @GetMapping("/by-status")
    public ResponseEntity<List<TripResponse>> getTripsByStatus(@RequestParam Status status, Pageable pageable) {
        return ResponseEntity.ok(tripService.getTripsByStatus(status, pageable));
    }

    @PostMapping
    public ResponseEntity<TripResponse> createTrip(@Valid @RequestBody TripRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tripService.createTrip(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TripResponse> updateTrip(@PathVariable Long id,
                                                   @Valid @RequestBody TripRequest request) {
        return ResponseEntity.ok(tripService.updateTrip(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrip(@PathVariable Long id) {
        tripService.deleteTrip(id);
        return ResponseEntity.noContent().build();
    }
}