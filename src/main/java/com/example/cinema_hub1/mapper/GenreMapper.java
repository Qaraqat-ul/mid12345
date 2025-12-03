package com.example.cinema_hub1.mapper;

import com.example.cinema_hub1.dto.GenreDTO;
import com.example.cinema_hub1.entity.Genre;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GenreMapper {

    GenreDTO toDto(Genre genre);

    Genre toEntity(GenreDTO dto);

    List<GenreDTO> toDtoList(List<Genre> genres);
}

