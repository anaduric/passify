package com.example.passify.country.service;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.service.ActivityLogService;
import com.example.passify.airline.repository.AirlineRepository;
import com.example.passify.config.SecurityUtils;
import com.example.passify.country.mapper.CountryMapper;
import com.example.passify.country.model.dto.CountryRequest;
import com.example.passify.country.model.dto.CountryResponse;
import com.example.passify.country.model.entity.Continent;
import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.EntityInUseException;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.passport.repository.PassportRepository;
import com.example.passify.review.repository.ReviewRepository;
import com.example.passify.travel_alert.repository.TravelAlertRepository;
import com.example.passify.trip_entry.repository.TripEntryRepository;
import com.example.passify.visa_requirement.repository.VisaRequirementRepository;
import com.example.passify.wishlist.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CountryService {
    @Autowired
    private CountryRepository repository;

    @Autowired
    private CountryMapper mapper;

    @Autowired
    private AirlineRepository airlineRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private TravelAlertRepository travelAlertRepository;

    @Autowired
    private TripEntryRepository tripEntryRepository;

    @Autowired
    private PassportRepository passportRepository;

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private VisaRequirementRepository visaRequirementRepository;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ActivityLogService activityLogService;

    public List<CountryResponse> getAllCountries(Pageable pageable) {
        return mapper.toResponseList(repository.findAll(pageable).getContent());
    }

    public CountryResponse getCountryById(Long id) {
        Country country = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return mapper.toResponse(country);
    }

    public CountryResponse createCountry(CountryRequest request) {
        Country entity = mapper.toEntity(request);
        Country country = repository.save(entity);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.CREATED, "Country", String.valueOf(country.getId()));

        return mapper.toResponse(country);
    }

    public CountryResponse updateCountry(Long id, CountryRequest request) {
        Country country = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        country.setName(request.getName());
        country.setIsoCode(request.getIsoCode());
        country.setCapital(request.getCapital());
        country.setContinent(request.getContinent());
        country.setCurrency(request.getCurrency());
        country.setLanguage(request.getLanguage());
        country.setFlagUrl(request.getFlagUrl());
        country.setPopulation(request.getPopulation());

        Country saved = repository.save(country);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.UPDATED, "Country", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public void deleteCountry(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException(id);

        if (airlineRepository.existsByCountryId(id))
            throw new EntityInUseException("Country", "Es existieren noch Airlines für dieses Land!");
        if (reviewRepository.existsByCountryId(id))
            throw new EntityInUseException("Country", "Es existieren noch Reviews für dieses Land!");
        if (travelAlertRepository.existsByCountryId(id))
            throw new EntityInUseException("Country", "Es existieren noch TravelAlerts für dieses Land!");
        if (tripEntryRepository.existsByCountryId(id))
            throw new EntityInUseException("Country", "Es existieren noch TripEntries für dieses Land!");
        if (passportRepository.existsByCountryId(id))
            throw new EntityInUseException("Country", "Es existieren noch Passports für dieses Land!");
        if (wishlistRepository.existsByCountryId(id))
            throw new EntityInUseException("Country", "Es existieren noch Wishlist-Einträge für dieses Land!");
        if (visaRequirementRepository.existsByFromCountryId(id) ||
                visaRequirementRepository.existsByToCountryId(id))
            throw new EntityInUseException("Country", "Es existieren noch VisaRequirements für dieses Land!");

        repository.deleteById(id);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.DELETED, "Country", String.valueOf(id));
    }

    public List<CountryResponse> searchCountries(String name) {
        List<Country> countries = repository.findByNameContainingIgnoreCase(name);
        return mapper.toResponseList(countries);
    }

    public List<CountryResponse> getTopPopulatedCountries() {
        List<Country> countries = repository.findTop5ByOrderByPopulationDesc();
        return mapper.toResponseList(countries);
    }

    public long countByContinent(Continent continent) {
        return repository.countByContinent(continent);
    }

    public List<CountryResponse> getCountriesByContinentAndName(Continent continent, String name, Pageable pageable) {
        return mapper.toResponseList(
                repository.findByContinentAndNameContainingIgnoreCase(continent, name, pageable).getContent()
        );
    }

    public List<CountryResponse> getCountriesByContinent(Continent continent, Pageable pageable) {
        return mapper.toResponseList(repository.findByContinent(continent, pageable).getContent());
    }

    public List<CountryResponse> searchCountries(String name, Pageable pageable) {
        return mapper.toResponseList(repository.findByNameContainingIgnoreCase(name, pageable).getContent());
    }

    private boolean isSecurityContextPresent() {
        return SecurityContextHolder.getContext().getAuthentication() != null;
    }

}
