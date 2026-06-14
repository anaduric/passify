package com.example.passify.tag.repository;

import com.example.passify.tag.model.entity.Tag;
import com.example.passify.tag.model.entity.TagCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {
    List<Tag> findByCategory(TagCategory category);
}