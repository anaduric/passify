package com.example.passify.tag.controller;

import com.example.passify.tag.model.dto.TagRequest;
import com.example.passify.tag.model.dto.TagResponse;
import com.example.passify.tag.model.entity.TagCategory;
import com.example.passify.tag.service.TagService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
public class TagController {

    @Autowired
    private TagService tagService;

    @GetMapping
    public ResponseEntity<List<TagResponse>> getAllTags() {
        return ResponseEntity.ok(tagService.getAllTags());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TagResponse> getTagById(@PathVariable Long id) {
        return ResponseEntity.ok(tagService.getTagById(id));
    }

    @GetMapping("/by-category")
    public ResponseEntity<List<TagResponse>> getTagsByCategory(@RequestParam TagCategory category) {
        return ResponseEntity.ok(tagService.getTagsByCategory(category));
    }

    @GetMapping("/country/{countryId}")
    public ResponseEntity<List<TagResponse>> getTagsByCountry(@PathVariable Long countryId) {
        return ResponseEntity.ok(tagService.getTagsByCountry(countryId));
    }

    @PostMapping
    public ResponseEntity<TagResponse> createTag(@Valid @RequestBody TagRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tagService.createTag(request));
    }

    @PostMapping("/country/{countryId}/add/{tagId}")
    public ResponseEntity<Void> addTagToCountry(@PathVariable Long countryId,
                                                @PathVariable Long tagId) {
        tagService.addTagToCountry(countryId, tagId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/country/{countryId}/remove/{tagId}")
    public ResponseEntity<Void> removeTagFromCountry(@PathVariable Long countryId,
                                                     @PathVariable Long tagId) {
        tagService.removeTagFromCountry(countryId, tagId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TagResponse> updateTag(@PathVariable Long id,
                                                 @Valid @RequestBody TagRequest request) {
        return ResponseEntity.ok(tagService.updateTag(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable Long id) {
        tagService.deleteTag(id);
        return ResponseEntity.noContent().build();
    }
}