package com.example.lostAndFound.repository;

import com.example.lostAndFound.entity.FoundItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoundItemRepository extends JpaRepository<FoundItem,Long> {
}
