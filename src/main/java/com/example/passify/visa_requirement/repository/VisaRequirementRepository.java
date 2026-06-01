package com.example.passify.visa_requirement.repository;

import com.example.passify.visa_requirement.model.entity.VisaRequirement;
import com.example.passify.visa_requirement.model.entity.VisaType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VisaRequirementRepository extends JpaRepository<VisaRequirement, Long> {
    List<VisaRequirement> findByFromCountryId(Long fromCountryId);
    List<VisaRequirement> findByToCountryId(Long toCountryId);
    List<VisaRequirement> findByVisaType(VisaType visaType);
    Optional<VisaRequirement> findByFromCountryIdAndToCountryId(Long fromCountryId, Long toCountryId);
    boolean existsByFromCountryIdAndToCountryId(Long fromCountryId, Long toCountryId);
}