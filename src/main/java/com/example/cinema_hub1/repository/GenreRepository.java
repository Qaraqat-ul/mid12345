package com.example.cinema_hub1.repository;

import com.example.cinema_hub1.entity.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GenreRepository extends JpaRepository<Genre, Long> {
}

