package com.example.lostAndFound.repository;

import com.example.lostAndFound.entity.LostItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LostItemRepository extends JpaRepository<LostItem,Long> {
    List<LostItem> id(Long id);
}
