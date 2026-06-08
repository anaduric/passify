package com.example.passify.travel_alert.controller;

import com.example.passify.travel_alert.model.dto.TravelAlertRequest;
import com.example.passify.travel_alert.model.dto.TravelAlertResponse;
import com.example.passify.travel_alert.model.entity.AlertType;
import com.example.passify.travel_alert.model.entity.Severity;
import com.example.passify.travel_alert.service.TravelAlertService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/travel-alerts")
public class TravelAlertController {

    @Autowired
    private TravelAlertService travelAlertService;

    @GetMapping
    public ResponseEntity<List<TravelAlertResponse>> getAllAlerts() {
        return ResponseEntity.ok(travelAlertService.getAllAlerts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TravelAlertResponse> getAlertById(@PathVariable Long id) {
        return ResponseEntity.ok(travelAlertService.getAlertById(id));
    }

    @GetMapping("/country/{countryId}")
    public ResponseEntity<List<TravelAlertResponse>> getAlertsByCountry(@PathVariable Long countryId) {
        return ResponseEntity.ok(travelAlertService.getAlertsByCountry(countryId));
    }

    @GetMapping("/active")
    public ResponseEntity<List<TravelAlertResponse>> getActiveAlerts() {
        return ResponseEntity.ok(travelAlertService.getActiveAlerts());
    }

    @GetMapping("/by-severity")
    public ResponseEntity<List<TravelAlertResponse>> getAlertsBySeverity(@RequestParam Severity severity) {
        return ResponseEntity.ok(travelAlertService.getAlertsBySeverity(severity));
    }

    @GetMapping("/by-type")
    public ResponseEntity<List<TravelAlertResponse>> getAlertsByType(@RequestParam AlertType alertType) {
        return ResponseEntity.ok(travelAlertService.getAlertsByType(alertType));
    }

    @PostMapping
    public ResponseEntity<TravelAlertResponse> createAlert(@Valid @RequestBody TravelAlertRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(travelAlertService.createAlert(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TravelAlertResponse> updateAlert(@PathVariable Long id,
                                                           @Valid @RequestBody TravelAlertRequest request) {
        return ResponseEntity.ok(travelAlertService.updateAlert(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAlert(@PathVariable Long id) {
        travelAlertService.deleteAlert(id);
        return ResponseEntity.noContent().build();
    }
}