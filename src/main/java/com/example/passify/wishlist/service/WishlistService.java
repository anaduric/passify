package com.example.passify.wishlist.service;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.service.ActivityLogService;
import com.example.passify.config.SecurityUtils;
import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.DuplicateWishlistEntryException;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.exception.UnauthorizedAccessException;
import com.example.passify.user.model.entity.User;
import com.example.passify.user.repository.UserRepository;
import com.example.passify.wishlist.mapper.WishlistMapper;
import com.example.passify.wishlist.model.dto.WishlistRequest;
import com.example.passify.wishlist.model.dto.WishlistResponse;
import com.example.passify.wishlist.model.entity.Priority;
import com.example.passify.wishlist.model.entity.Wishlist;
import com.example.passify.wishlist.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishlistService {

    @Autowired
    private WishlistRepository repository;

    @Autowired
    private WishlistMapper mapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ActivityLogService activityLogService;

    public List<WishlistResponse> getWishlistByUser(Long userId) {
        if (!securityUtils.isAdmin() && !securityUtils.getCurrentUserId().equals(userId)) {
            throw new ResourceNotFoundException(userId);
        }
        return mapper.toResponseList(repository.findByUserId(userId));
    }

    public WishlistResponse getWishlistEntryById(Long id) {
        Wishlist wishlist = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (!securityUtils.isAdmin() &&
                !wishlist.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new ResourceNotFoundException(id);
        }
        return mapper.toResponse(wishlist);
    }

    public List<WishlistResponse> getByUserAndPriority(Long userId, Priority priority) {
        if (!securityUtils.isAdmin() && !securityUtils.getCurrentUserId().equals(userId)) {
            throw new ResourceNotFoundException(userId);
        }
        return mapper.toResponseList(repository.findByUserIdAndPriority(userId, priority));
    }

    public List<WishlistResponse> getByUserAndTargetYear(Long userId, Integer targetYear) {
        if (!securityUtils.isAdmin() && !securityUtils.getCurrentUserId().equals(userId)) {
            throw new ResourceNotFoundException(userId);
        }
        return mapper.toResponseList(repository.findByUserIdAndTargetYear(userId, targetYear));
    }

    public WishlistResponse addToWishlist(WishlistRequest request) {
        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin() && !request.getUserId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst keine Wunschzettel-Einträge für andere User erstellen!");
        }

        if (repository.existsByUserIdAndCountryId(request.getUserId(), request.getCountryId())) {
            throw new DuplicateWishlistEntryException(request.getUserId(), request.getCountryId());
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getUserId()));

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getCountryId()));

        Wishlist wishlist = mapper.toEntity(request);
        wishlist.setUser(user);
        wishlist.setCountry(country);

        Wishlist saved = repository.save(wishlist);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.CREATED, "Wishlist", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public WishlistResponse updateWishlistEntry(Long id, WishlistRequest request) {
        Wishlist wishlist = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (!securityUtils.isAdmin() &&
                !wishlist.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new ResourceNotFoundException(id);
        }

        wishlist.setPriority(request.getPriority());
        wishlist.setTargetYear(request.getTargetYear());
        wishlist.setNotes(request.getNotes());

        Wishlist saved = repository.save(wishlist);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.UPDATED, "Wishlist", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public void removeFromWishlist(Long id) {
        Wishlist wishlist = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (!securityUtils.isAdmin() &&
                !wishlist.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new ResourceNotFoundException(id);
        }
        repository.deleteById(id);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.DELETED, "Wishlist", String.valueOf(id));
    }
}