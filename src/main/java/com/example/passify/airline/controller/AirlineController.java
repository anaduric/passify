package com.example.passify.airline.controller;

import com.example.passify.airline.model.dto.AirlineRequest;
import com.example.passify.airline.model.dto.AirlineResponse;
import com.example.passify.airline.service.AirlineService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/airlines")
public class AirlineController {

    @Autowired
    private AirlineService airlineService;

    @GetMapping
    public ResponseEntity<List<AirlineResponse>> getAllAirlines() {
        return ResponseEntity.ok(airlineService.getAllAirlines());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AirlineResponse> getAirlineById(@PathVariable Long id) {
        return ResponseEntity.ok(airlineService.getAirlineById(id));
    }

    @GetMapping("/iata/{iataCode}")
    public ResponseEntity<AirlineResponse> getByIataCode(@PathVariable String iataCode) {
        return ResponseEntity.ok(airlineService.getByIataCode(iataCode));
    }

    @GetMapping("/country/{countryId}")
    public ResponseEntity<List<AirlineResponse>> getAirlinesByCountry(@PathVariable Long countryId) {
        return ResponseEntity.ok(airlineService.getAirlinesByCountry(countryId));
    }

    @GetMapping("/active")
    public ResponseEntity<List<AirlineResponse>> getActiveAirlines() {
        return ResponseEntity.ok(airlineService.getActiveAirlines());
    }

    @PostMapping
    public ResponseEntity<AirlineResponse> createAirline(@Valid @RequestBody AirlineRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(airlineService.createAirline(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AirlineResponse> updateAirline(@PathVariable Long id,
                                                         @Valid @RequestBody AirlineRequest request) {
        return ResponseEntity.ok(airlineService.updateAirline(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAirline(@PathVariable Long id) {
        airlineService.deleteAirline(id);
        return ResponseEntity.noContent().build();
    }
}