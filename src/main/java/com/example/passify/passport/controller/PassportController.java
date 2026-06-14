package com.example.passify.passport.controller;

import com.example.passify.passport.model.dto.PassportRequest;
import com.example.passify.passport.model.dto.PassportResponse;
import com.example.passify.passport.service.PassportService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/passports")
public class PassportController {

    @Autowired
    private PassportService passportService;

    @GetMapping
    public ResponseEntity<List<PassportResponse>> getPassportsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(passportService.getPassportsByUser(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PassportResponse> getPassportById(@PathVariable Long userId,
                                                            @PathVariable Long id) {
        return ResponseEntity.ok(passportService.getPassportById(userId, id));
    }

    @GetMapping("/expired")
    public ResponseEntity<List<PassportResponse>> getExpiredPassports(@PathVariable Long userId) {
        return ResponseEntity.ok(passportService.getExpiredPassports());
    }

    @PostMapping
    public ResponseEntity<PassportResponse> createPassport(@PathVariable Long userId,
                                                           @Valid @RequestBody PassportRequest request) {
        request.setUserId(userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(passportService.createPassport(userId, request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PassportResponse> updatePassport(@PathVariable Long userId,
                                                           @PathVariable Long id,
                                                           @Valid @RequestBody PassportRequest request) {
        request.setUserId(userId);
        return ResponseEntity.ok(passportService.updatePassport(userId, id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePassport(@PathVariable Long userId,
                                               @PathVariable Long id) {
        passportService.deletePassport(userId, id);
        return ResponseEntity.noContent().build();
    }
}