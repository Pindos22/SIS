package com.example.sis.repository;

import com.example.sis.entity.Score;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScoreRepository
        extends JpaRepository<Score,Integer> {
}