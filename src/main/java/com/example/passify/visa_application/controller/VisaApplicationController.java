package com.example.passify.visa_application.controller;

import com.example.passify.visa_application.model.dto.VisaApplicationRequest;
import com.example.passify.visa_application.model.dto.VisaApplicationResponse;
import com.example.passify.visa_application.model.entity.ApplicationStatus;
import com.example.passify.visa_application.service.VisaApplicationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/visa-applications")
public class VisaApplicationController {

    @Autowired
    private VisaApplicationService visaApplicationService;

    @GetMapping
    public ResponseEntity<List<VisaApplicationResponse>> getAllApplications() {
        return ResponseEntity.ok(visaApplicationService.getAllApplications());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VisaApplicationResponse> getApplicationById(@PathVariable Long id) {
        return ResponseEntity.ok(visaApplicationService.getApplicationById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<VisaApplicationResponse>> getApplicationsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(visaApplicationService.getApplicationsByUser(userId));
    }

    @GetMapping("/by-status")
    public ResponseEntity<List<VisaApplicationResponse>> getByStatus(@RequestParam ApplicationStatus status) {
        return ResponseEntity.ok(visaApplicationService.getApplicationsByStatus(status));
    }

    @GetMapping("/user/{userId}/by-status")
    public ResponseEntity<List<VisaApplicationResponse>> getByUserAndStatus(
            @PathVariable Long userId,
            @RequestParam ApplicationStatus status) {
        return ResponseEntity.ok(visaApplicationService.getApplicationsByUserAndStatus(userId, status));
    }

    @PostMapping
    public ResponseEntity<VisaApplicationResponse> createApplication(
            @Valid @RequestBody VisaApplicationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(visaApplicationService.createApplication(request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<VisaApplicationResponse> updateStatus(
            @PathVariable Long id,
            @RequestParam ApplicationStatus status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate approvalDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate expiryDate) {
        return ResponseEntity.ok(visaApplicationService.updateStatus(id, status, approvalDate, expiryDate));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApplication(@PathVariable Long id) {
        visaApplicationService.deleteApplication(id);
        return ResponseEntity.noContent().build();
    }
}