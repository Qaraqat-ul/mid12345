package com.example.cinema_hub1.mapper;

import com.example.cinema_hub1.dto.MovieDTO;
import com.example.cinema_hub1.entity.Genre;
import com.example.cinema_hub1.entity.Movie;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface MovieMapper {

    @Mapping(source = "cinema.id", target = "cinemaId")
    @Mapping(source = "genres", target = "genreIds")
    MovieDTO toDto(Movie movie);

    @Mapping(target = "cinema", ignore = true)
    @Mapping(target = "genres", ignore = true)
    Movie toEntity(MovieDTO dto);

    List<MovieDTO> toDtoList(List<Movie> movies);

    default List<Long> map(List<Genre> genres) {
        if (genres == null) {
            return null;
        }
        return genres.stream()
                .map(Genre::getId)
                .collect(Collectors.toList());
    }
}

