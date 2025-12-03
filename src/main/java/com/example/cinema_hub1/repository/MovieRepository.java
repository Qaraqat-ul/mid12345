package com.example.cinema_hub1.repository;

import com.example.cinema_hub1.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
