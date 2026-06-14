package com.example.passify.visa_requirement.controller;

import com.example.passify.visa_requirement.model.dto.VisaRequirementRequest;
import com.example.passify.visa_requirement.model.dto.VisaRequirementResponse;
import com.example.passify.visa_requirement.model.entity.VisaType;
import com.example.passify.visa_requirement.service.VisaRequirementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/visa-requirements")
public class VisaRequirementController {

    @Autowired
    private VisaRequirementService visaRequirementService;

    @GetMapping
    public ResponseEntity<List<VisaRequirementResponse>> getRequirements(
            @RequestParam(required = false) Long fromCountryId,
            @RequestParam(required = false) Long toCountryId,
            @RequestParam(required = false) VisaType visaType,
            Pageable pageable) {

        if (fromCountryId != null && toCountryId != null) {
            return ResponseEntity.ok(List.of(visaRequirementService.getByFromAndToCountry(fromCountryId, toCountryId)));
        }
        if (fromCountryId != null && visaType != null) {
            return ResponseEntity.ok(visaRequirementService.getByFromCountryAndVisaType(fromCountryId, visaType, pageable));
        }
        if (fromCountryId != null) {
            return ResponseEntity.ok(visaRequirementService.getByFromCountry(fromCountryId, pageable));
        }
        if (toCountryId != null) {
            return ResponseEntity.ok(visaRequirementService.getByToCountry(toCountryId, pageable));
        }
        if (visaType != null) {
            return ResponseEntity.ok(visaRequirementService.getByVisaType(visaType, pageable));
        }

        return ResponseEntity.ok(visaRequirementService.getAllRequirements(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VisaRequirementResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(visaRequirementService.getById(id));
    }

    @GetMapping("/ranking")
    public ResponseEntity<List<Map<String, Object>>> getPassportPowerRanking() {
        return ResponseEntity.ok(visaRequirementService.getPassportPowerRanking());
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