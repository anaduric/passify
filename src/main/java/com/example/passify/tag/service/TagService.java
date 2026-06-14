package com.example.passify.tag.service;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.service.ActivityLogService;
import com.example.passify.config.SecurityUtils;
import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.EntityInUseException;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.tag.mapper.TagMapper;
import com.example.passify.tag.model.dto.TagRequest;
import com.example.passify.tag.model.dto.TagResponse;
import com.example.passify.tag.model.entity.Tag;
import com.example.passify.tag.model.entity.TagCategory;
import com.example.passify.tag.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TagService {

    @Autowired
    private TagRepository repository;

    @Autowired
    private TagMapper mapper;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ActivityLogService activityLogService;

    public List<TagResponse> getAllTags() {
        return mapper.toResponseList(repository.findAll());
    }

    public TagResponse getTagById(Long id) {
        Tag tag = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return mapper.toResponse(tag);
    }

    public List<TagResponse> getTagsByCategory(TagCategory category) {
        return mapper.toResponseList(repository.findByCategory(category));
    }

    public TagResponse createTag(TagRequest request) {
        Tag tag = mapper.toEntity(request);
        Tag saved = repository.save(tag);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.CREATED, "Tag", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public TagResponse updateTag(Long id, TagRequest request) {
        Tag tag = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        tag.setName(request.getName());
        tag.setCategory(request.getCategory());
        Tag saved = repository.save(tag);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.UPDATED, "Tag", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    @Transactional
    public void deleteTag(Long id) {
        Tag tag = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (!tag.getCountries().isEmpty())
            throw new EntityInUseException("Tag", "Tag ist noch " + tag.getCountries().size() + " Ländern zugewiesen! Bitte zuerst den Tag von allen Ländern entfernen.");

        repository.deleteById(id);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.DELETED, "Tag", String.valueOf(id));
    }

    @Transactional
    public void addTagToCountry(Long countryId, Long tagId) {
        Country country = countryRepository.findById(countryId)
                .orElseThrow(() -> new ResourceNotFoundException(countryId));

        Tag tag = repository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException(tagId));

        if (!country.getTags().contains(tag)) {
            country.getTags().add(tag);
            countryRepository.save(country);

            Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
            activityLogService.log(currentUserId, Action.UPDATED, "Country-Tag-Link", "Country: " + countryId + " -> Tag: " + tagId);
        }
    }

    @Transactional
    public void removeTagFromCountry(Long countryId, Long tagId) {
        Country country = countryRepository.findById(countryId)
                .orElseThrow(() -> new ResourceNotFoundException(countryId));

        Tag tag = repository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException(tagId));

        if (country.getTags().contains(tag)) {
            country.getTags().remove(tag);
            countryRepository.save(country);

            Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
            activityLogService.log(currentUserId, Action.UPDATED, "Country-Tag-Unlink", "Country: " + countryId + " -> Tag: " + tagId);
        }
    }

    public List<TagResponse> getTagsByCountry(Long countryId) {
        Country country = countryRepository.findById(countryId)
                .orElseThrow(() -> new ResourceNotFoundException(countryId));

        return mapper.toResponseList(country.getTags());
    }

    private boolean isSecurityContextPresent() {
        return SecurityContextHolder.getContext().getAuthentication() != null;
    }
}