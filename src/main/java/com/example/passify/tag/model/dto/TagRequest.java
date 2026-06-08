package com.example.passify.tag.model.dto;

import com.example.passify.tag.model.entity.TagCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TagRequest {

    @NotBlank(message = "Name darf nicht leer sein!")
    @Size(min = 2, max = 50, message = "Name muss zwischen 2 und 50 Zeichen lang sein!")
    private String name;

    @NotNull(message = "Kategorie muss angegeben werden!")
    private TagCategory category;
}