package com.example.passify.tag.model.dto;

import com.example.passify.tag.model.entity.TagCategory;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TagResponse {
    private Long id;
    private String name;
    private TagCategory category;
}