package com.example.passify.extensions.statistics;

import com.example.passify.trip.model.entity.Status;
import com.example.passify.trip.repository.TripRepository;
import com.example.passify.trip_entry.repository.TripEntryRepository;
import com.example.passify.review.repository.ReviewRepository;
import com.example.passify.visa_requirement.repository.VisaRequirementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StatisticsService {

    @Autowired
    private TripEntryRepository tripEntryRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private VisaRequirementRepository visaRequirementRepository;

    public List<Map<String, Object>> getMostVisitedCountries() {
        return tripEntryRepository.findMostVisitedCountries();
    }

    public List<Map<String, Object>> getTopRatedCountries() {
        return reviewRepository.findTopRatedCountries();
    }

    public Map<String, Object> getAverageTripBudget() {
        Double average = tripRepository.findAverageBudget();
        Map<String, Object> result = new HashMap<>();
        result.put("averageBudget", average != null ? Math.round(average * 100.0) / 100.0 : 0);
        return result;
    }

    public List<Map<String, Object>> getPassportPowerRanking() {
        return visaRequirementRepository.findPassportPowerRanking();
    }

    public List<Map<String, Object>> getTripCountByStatus() {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Status status : Status.values()) {
            Map<String, Object> entry = new HashMap<>();
            entry.put("status", status.name());
            entry.put("count", tripRepository.countByStatus(status));
            result.add(entry);
        }
        return result;
    }

    public List<Map<String, Object>> getReachableCountries(String passportIsoCode) {
        return visaRequirementRepository.findReachableCountries(passportIsoCode);
    }
}