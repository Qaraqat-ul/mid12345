package com.example.cinema_hub1.repository;

import com.example.cinema_hub1.entity.Cinema;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CinemaRepository extends JpaRepository<Cinema, Long> {
}

