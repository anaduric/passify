package com.example.passify.wishlist.model.dto;

import com.example.passify.wishlist.model.entity.Priority;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WishlistResponse {
    private Long id;
    private Long userId;
    private String userFirstName;
    private String userLastName;
    private Long countryId;
    private String countryName;
    private String flagUrl;
    private Priority priority;
    private Integer targetYear;
    private String notes;
}