package com.example.passify.visa_requirement.controller;

import com.example.passify.visa_requirement.model.dto.VisaRequirementRequest;
import com.example.passify.visa_requirement.model.dto.VisaRequirementResponse;
import com.example.passify.visa_requirement.model.entity.VisaType;
import com.example.passify.visa_requirement.service.VisaRequirementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visa-requirements")
public class VisaRequirementController {

    @Autowired
    private VisaRequirementService visaRequirementService;

    @GetMapping
    public ResponseEntity<List<VisaRequirementResponse>> getAllRequirements() {
        return ResponseEntity.ok(visaRequirementService.getAllRequirements());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VisaRequirementResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(visaRequirementService.getById(id));
    }

    @GetMapping("/from/{fromCountryId}")
    public ResponseEntity<List<VisaRequirementResponse>> getByFromCountry(@PathVariable Long fromCountryId) {
        return ResponseEntity.ok(visaRequirementService.getByFromCountry(fromCountryId));
    }

    @GetMapping("/to/{toCountryId}")
    public ResponseEntity<List<VisaRequirementResponse>> getByToCountry(@PathVariable Long toCountryId) {
        return ResponseEntity.ok(visaRequirementService.getByToCountry(toCountryId));
    }

    @GetMapping("/check")
    public ResponseEntity<VisaRequirementResponse> checkVisa(@RequestParam Long fromCountryId,
                                                             @RequestParam Long toCountryId) {
        return ResponseEntity.ok(visaRequirementService.getByFromAndToCountry(fromCountryId, toCountryId));
    }

    @GetMapping("/by-type")
    public ResponseEntity<List<VisaRequirementResponse>> getByVisaType(@RequestParam VisaType visaType) {
        return ResponseEntity.ok(visaRequirementService.getByVisaType(visaType));
    }

    @PostMapping
    public ResponseEntity<VisaRequirementResponse> createRequirement(@Valid @RequestBody VisaRequirementRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(visaRequirementService.createRequirement(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VisaRequirementResponse> updateRequirement(@PathVariable Long id,
                                                                     @Valid @RequestBody VisaRequirementRequest request) {
        return ResponseEntity.ok(visaRequirementService.updateRequirement(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRequirement(@PathVariable Long id) {
        visaRequirementService.deleteRequirement(id);
        return ResponseEntity.noContent().build();
    }
}