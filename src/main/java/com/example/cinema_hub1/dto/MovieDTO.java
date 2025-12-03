package com.example.cinema_hub1.dto;

import lombok.Data;
import java.util.List;

@Data
public class MovieDTO {
    private Long id;
    private String title;
    private String description;
    private String ageRating;
    private Integer durationMinutes;
    private Integer releaseYear;

    private Long cinemaId;
    private List<Long> genreIds;
}

