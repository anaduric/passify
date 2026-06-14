package com.example.passify.trip_entry.controller;

import com.example.passify.trip_entry.model.dto.TripEntryRequest;
import com.example.passify.trip_entry.model.dto.TripEntryResponse;
import com.example.passify.trip_entry.service.TripEntryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trips/{tripId}/entries")
public class TripEntryController {

    @Autowired
    private TripEntryService tripEntryService;

    @GetMapping
    public ResponseEntity<List<TripEntryResponse>> getEntriesByTrip(@PathVariable Long tripId) {
        return ResponseEntity.ok(tripEntryService.getEntriesByTrip(tripId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TripEntryResponse> getEntryById(@PathVariable Long tripId,
                                                          @PathVariable Long id) {
        return ResponseEntity.ok(tripEntryService.getEntryById(tripId, id));
    }

    @PostMapping
    public ResponseEntity<TripEntryResponse> createEntry(@PathVariable Long tripId,
                                                         @Valid @RequestBody TripEntryRequest request) {
        request.setTripId(tripId);
        return ResponseEntity.status(HttpStatus.CREATED).body(tripEntryService.createEntry(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TripEntryResponse> updateEntry(@PathVariable Long tripId,
                                                         @PathVariable Long id,
                                                         @Valid @RequestBody TripEntryRequest request) {
        request.setTripId(tripId);
        return ResponseEntity.ok(tripEntryService.updateEntry(tripId, id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntry(@PathVariable Long tripId,
                                            @PathVariable Long id) {
        tripEntryService.deleteEntry(tripId, id);
        return ResponseEntity.noContent().build();
    }
}