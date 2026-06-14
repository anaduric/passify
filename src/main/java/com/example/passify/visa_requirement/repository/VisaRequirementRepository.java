package com.example.passify.visa_requirement.repository;

import com.example.passify.visa_requirement.model.entity.VisaRequirement;
import com.example.passify.visa_requirement.model.entity.VisaType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public interface VisaRequirementRepository extends JpaRepository<VisaRequirement, Long> {
    Page<VisaRequirement> findByFromCountryId(Long fromCountryId, Pageable pageable);

    Page<VisaRequirement> findByToCountryId(Long toCountryId, Pageable pageable);

    Page<VisaRequirement> findByVisaType(VisaType visaType, Pageable pageable);

    Page<VisaRequirement> findByFromCountryIdAndVisaType(Long fromCountryId, VisaType visaType, Pageable pageable);

    Optional<VisaRequirement> findByFromCountryIdAndToCountryId(Long fromCountryId, Long toCountryId);

    boolean existsByFromCountryIdAndToCountryId(Long fromCountryId, Long toCountryId);

    @Query("SELECT vr.fromCountry.name as countryName, COUNT(vr) as visaFreeCount " +
            "FROM VisaRequirement vr WHERE vr.visaType = 'VISA_FREE' " +
            "GROUP BY vr.fromCountry.name ORDER BY visaFreeCount DESC")
    List<Map<String, Object>> findPassportPowerRanking();

    @Query("SELECT vr.toCountry.name as countryName, vr.toCountry.isoCode as isoCode " +
            "FROM VisaRequirement vr " +
            "WHERE vr.fromCountry.isoCode = :passportIsoCode " +
            "AND vr.visaType = 'VISA_FREE'")
    List<Map<String, Object>> findReachableCountries(@Param("passportIsoCode") String passportIsoCode);

    boolean existsByFromCountryId(Long id);

    boolean existsByToCountryId(Long id);
}