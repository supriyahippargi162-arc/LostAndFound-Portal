package com.example.lostAndFound.repository;

import com.example.lostAndFound.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository extends JpaRepository<Claim,Long> {
}
