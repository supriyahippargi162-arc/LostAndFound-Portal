package com.example.lostAndFound.repository;

import com.example.lostAndFound.entity.FoundItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FoundItemRepository extends JpaRepository<FoundItem,Long> {
   List<FoundItem> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String title,String description);
}
