package com.example.passify.extensions.statistics;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    @GetMapping("/countries/most-visited")
    public ResponseEntity<List<Map<String, Object>>> getMostVisitedCountries() {
        return ResponseEntity.ok(statisticsService.getMostVisitedCountries());
    }

    @GetMapping("/reviews/top-rated")
    public ResponseEntity<List<Map<String, Object>>> getTopRatedCountries() {
        return ResponseEntity.ok(statisticsService.getTopRatedCountries());
    }

    @GetMapping("/trips/average-budget")
    public ResponseEntity<Map<String, Object>> getAverageTripBudget() {
        return ResponseEntity.ok(statisticsService.getAverageTripBudget());
    }

    @GetMapping("/passports/power-ranking")
    public ResponseEntity<List<Map<String, Object>>> getPassportPowerRanking() {
        return ResponseEntity.ok(statisticsService.getPassportPowerRanking());
    }

    @GetMapping("/trips/by-status")
    public ResponseEntity<List<Map<String, Object>>> getTripCountByStatus() {
        return ResponseEntity.ok(statisticsService.getTripCountByStatus());
    }

    @GetMapping("/countries/reachable")
    public ResponseEntity<List<Map<String, Object>>> getReachableCountries(@RequestParam String passport) {
        return ResponseEntity.ok(statisticsService.getReachableCountries(passport));
    }
}