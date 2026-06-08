package com.example.passify.tag.mapper;

import com.example.passify.tag.model.dto.TagRequest;
import com.example.passify.tag.model.dto.TagResponse;
import com.example.passify.tag.model.entity.Tag;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TagMapper {

    TagResponse toResponse(Tag tag);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "countries", ignore = true)
    Tag toEntity(TagRequest request);

    List<TagResponse> toResponseList(List<Tag> tags);
}