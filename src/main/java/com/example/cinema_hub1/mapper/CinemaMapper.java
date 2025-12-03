package com.example.cinema_hub1.mapper;

import com.example.cinema_hub1.dto.CinemaDTO;
import com.example.cinema_hub1.entity.Cinema;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CinemaMapper {

    CinemaDTO toDto(Cinema cinema);

    Cinema toEntity(CinemaDTO dto);

    List<CinemaDTO> toDtoList(List<Cinema> cinemas);
}
