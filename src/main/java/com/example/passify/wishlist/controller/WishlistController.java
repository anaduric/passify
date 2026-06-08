package com.example.passify.wishlist.controller;

import com.example.passify.wishlist.model.dto.WishlistRequest;
import com.example.passify.wishlist.model.dto.WishlistResponse;
import com.example.passify.wishlist.model.entity.Priority;
import com.example.passify.wishlist.service.WishlistService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/wishlist")
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

    @GetMapping
    public ResponseEntity<List<WishlistResponse>> getWishlist(@PathVariable Long userId) {
        return ResponseEntity.ok(wishlistService.getWishlistByUser(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WishlistResponse> getWishlistEntryById(@PathVariable Long userId,
                                                                 @PathVariable Long id) {
        return ResponseEntity.ok(wishlistService.getWishlistEntryById(id));
    }

    @GetMapping("/by-priority")
    public ResponseEntity<List<WishlistResponse>> getByPriority(@PathVariable Long userId,
                                                                @RequestParam Priority priority) {
        return ResponseEntity.ok(wishlistService.getByUserAndPriority(userId, priority));
    }

    @GetMapping("/by-year")
    public ResponseEntity<List<WishlistResponse>> getByTargetYear(@PathVariable Long userId,
                                                                  @RequestParam Integer targetYear) {
        return ResponseEntity.ok(wishlistService.getByUserAndTargetYear(userId, targetYear));
    }

    @PostMapping
    public ResponseEntity<WishlistResponse> addToWishlist(@PathVariable Long userId,
                                                          @Valid @RequestBody WishlistRequest request) {
        request.setUserId(userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(wishlistService.addToWishlist(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WishlistResponse> updateWishlistEntry(@PathVariable Long userId,
                                                                @PathVariable Long id,
                                                                @Valid @RequestBody WishlistRequest request) {
        request.setUserId(userId);
        return ResponseEntity.ok(wishlistService.updateWishlistEntry(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeFromWishlist(@PathVariable Long userId,
                                                   @PathVariable Long id) {
        wishlistService.removeFromWishlist(id);
        return ResponseEntity.noContent().build();
    }
}