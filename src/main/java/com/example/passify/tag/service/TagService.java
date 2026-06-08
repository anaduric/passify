package com.example.passify.tag.service;

import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.tag.mapper.TagMapper;
import com.example.passify.tag.model.dto.TagRequest;
import com.example.passify.tag.model.dto.TagResponse;
import com.example.passify.tag.model.entity.Tag;
import com.example.passify.tag.model.entity.TagCategory;
import com.example.passify.tag.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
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
        return mapper.toResponse(repository.save(tag));
    }

    public TagResponse updateTag(Long id, TagRequest request) {
        Tag tag = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        tag.setName(request.getName());
        tag.setCategory(request.getCategory());

        return mapper.toResponse(repository.save(tag));
    }

    public void deleteTag(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException(id);
        repository.deleteById(id);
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
        }
    }

    public void removeTagFromCountry(Long countryId, Long tagId) {
        Country country = countryRepository.findById(countryId)
                .orElseThrow(() -> new ResourceNotFoundException(countryId));

        Tag tag = repository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException(tagId));

        country.getTags().remove(tag);
        countryRepository.save(country);
    }

    public List<TagResponse> getTagsByCountry(Long countryId) {
        Country country = countryRepository.findById(countryId)
                .orElseThrow(() -> new ResourceNotFoundException(countryId));

        return mapper.toResponseList(country.getTags());
    }
}