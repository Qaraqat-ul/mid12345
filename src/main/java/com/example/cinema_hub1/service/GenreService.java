package com.example.cinema_hub1.service;

import com.example.cinema_hub1.dto.GenreDTO;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Arrays;
import java.util.List;

public interface GenreService {

    List<GenreDTO> getAll();

    GenreDTO getById(Long id);

    GenreDTO create(GenreDTO dto);

    GenreDTO update(Long id, GenreDTO dto);

    void delete(Long id);
}














//package com.example.cinema.hub.mapper;
//
//import com.example.cinema.hub.dto.CinemaDTO;
//import com.example.cinema.hub.entity.Cinema;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//@SpringBootTest
//class CinemaMapperTest {
//
//    @Autowired
//    private CinemaMapper cinemaMapper;
//
//    @Test
//    void convertEntityToDtoTest() {
//        Cinema cinema = new Cinema();
//        cinema.setId(1L);
//        cinema.setName("Chaplin Mega");
//        cinema.setAddress("Mega Center, Almaty");
//        cinema.setCity("Almaty");
//
//        CinemaDTO dto = cinemaMapper.toDto(cinema);
//
//        Assertions.assertNotNull(dto);
//        Assertions.assertNotNull(dto.getId());
//        Assertions.assertNotNull(dto.getName());
//        Assertions.assertNotNull(dto.getAddress());
//        Assertions.assertNotNull(dto.getCity());
//
//        Assertions.assertEquals(cinema.getId(), dto.getId());
//        Assertions.assertEquals(cinema.getName(), dto.getName());
//        Assertions.assertEquals(cinema.getAddress(), dto.getAddress());
//        Assertions.assertEquals(cinema.getCity(), dto.getCity());
//    }
//
//    @Test
//    void convertDtoToEntityTest() {
//        CinemaDTO dto = new CinemaDTO();
//        dto.setId(2L);
//        dto.setName("Kinopark 8");
//        dto.setAddress("Dostyk Plaza, Almaty");
//        dto.setCity("Almaty");
//
//        Cinema cinema = cinemaMapper.toEntity(dto);
//
//        Assertions.assertNotNull(cinema);
//        Assertions.assertNotNull(cinema.getId());
//        Assertions.assertNotNull(cinema.getName());
//        Assertions.assertNotNull(cinema.getAddress());
//        Assertions.assertNotNull(cinema.getCity());
//
//        Assertions.assertEquals(dto.getId(), cinema.getId());
//        Assertions.assertEquals(dto.getName(), cinema.getName());
//        Assertions.assertEquals(dto.getAddress(), cinema.getAddress());
//        Assertions.assertEquals(dto.getCity(), cinema.getCity());
//    }
//}
//



//package com.example.cinema.hub.mapper;
//
//import com.example.cinema.hub.dto.GenreDTO;
//import com.example.cinema.hub.entity.Genre;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//@SpringBootTest
//class GenreMapperTest {
//
//    @Autowired
//    private GenreMapper genreMapper;
//
//    @Test
//    void convertEntityToDtoTest() {
//        Genre genre = new Genre();
//        genre.setId(1L);
//        genre.setName("Action");
//
//        GenreDTO dto = genreMapper.toDto(genre);
//
//        Assertions.assertNotNull(dto);
//        Assertions.assertNotNull(dto.getId());
//        Assertions.assertNotNull(dto.getName());
//
//        Assertions.assertEquals(genre.getId(), dto.getId());
//        Assertions.assertEquals(genre.getName(), dto.getName());
//    }
//
//    @Test
//    void convertDtoToEntityTest() {
//        GenreDTO dto = new GenreDTO();
//        dto.setId(2L);
//        dto.setName("Comedy");
//
//        Genre genre = genreMapper.toEntity(dto);
//
//        Assertions.assertNotNull(genre);
//        Assertions.assertNotNull(genre.getId());
//        Assertions.assertNotNull(genre.getName());
//
//        Assertions.assertEquals(dto.getId(), genre.getId());
//        Assertions.assertEquals(dto.getName(), genre.getName());
//    }
//}


//
//package com.example.cinema.hub.mapper;
//
//import com.example.cinema.hub.dto.MovieDTO;
//import com.example.cinema.hub.entity.Cinema;
//import com.example.cinema.hub.entity.Genre;
//import com.example.cinema.hub.entity.Movie;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.util.Arrays;
//import java.util.List;
//
//@SpringBootTest
//class MovieMapperTest {
//
//    @Autowired
//    private MovieMapper movieMapper;
//
//    @Test
//    void convertEntityToDtoTest() {
//        Cinema cinema = new Cinema();
//        cinema.setId(1L);
//        cinema.setName("Chaplin Mega");
//
//        Genre g1 = new Genre();
//        g1.setId(1L);
//        g1.setName("Action");
//
//        Genre g2 = new Genre();
//        g2.setId(2L);
//        g2.setName("Comedy");
//
//        Movie movie = new Movie();
//        movie.setId(10L);
//        movie.setTitle("Test Movie");
//        movie.setDurationMinutes(120);
//        movie.setAgeRating("16+");
//        movie.setDescription("Some description");
//        movie.setReleaseYear(2020);
//        movie.setCinema(cinema);
//        movie.setGenres(Arrays.asList(g1, g2));
//
//        MovieDTO dto = movieMapper.toDto(movie);
//
//        Assertions.assertNotNull(dto);
//        Assertions.assertNotNull(dto.getId());
//        Assertions.assertNotNull(dto.getTitle());
//        Assertions.assertNotNull(dto.getAgeRating());
//        Assertions.assertNotNull(dto.getDurationMinutes());
//        Assertions.assertNotNull(dto.getReleaseYear());
//        Assertions.assertNotNull(dto.getCinemaId());
//        Assertions.assertNotNull(dto.getGenreIds());
//
//        Assertions.assertEquals(movie.getId(), dto.getId());
//        Assertions.assertEquals(movie.getTitle(), dto.getTitle());
//        Assertions.assertEquals(movie.getAgeRating(), dto.getAgeRating());
//        Assertions.assertEquals(movie.getDurationMinutes(), dto.getDurationMinutes());
//        Assertions.assertEquals(movie.getReleaseYear(), dto.getReleaseYear());
//        Assertions.assertEquals(movie.getCinema().getId(), dto.getCinemaId());
//
//        List<Long> genreIds = dto.getGenreIds();
//        Assertions.assertEquals(2, genreIds.size());
//        Assertions.assertTrue(genreIds.contains(1L));
//        Assertions.assertTrue(genreIds.contains(2L));
//    }
//
//    @Test
//    void convertDtoToEntityTest() {
//        MovieDTO dto = new MovieDTO();
//        dto.setId(20L);
//        dto.setTitle("Dto Movie");
//        dto.setDurationMinutes(130);
//        dto.setAgeRating("12+");
//        dto.setDescription("Dto description");
//        dto.setReleaseYear(2021);
//        dto.setCinemaId(1L);
//        dto.setGenreIds(Arrays.asList(1L, 3L));
//
//        Movie movie = movieMapper.toEntity(dto);
//
//        Assertions.assertNotNull(movie);
//        Assertions.assertNotNull(movie.getId());
//        Assertions.assertNotNull(movie.getTitle());
//        Assertions.assertNotNull(movie.getAgeRating());
//        Assertions.assertNotNull(movie.getDurationMinutes());
//        Assertions.assertNotNull(movie.getReleaseYear());
//        Assertions.assertNotNull(movie.getCinema());
//        Assertions.assertNotNull(movie.getGenres());
//
//        Assertions.assertEquals(dto.getId(), movie.getId());
//        Assertions.assertEquals(dto.getTitle(), movie.getTitle());
//        Assertions.assertEquals(dto.getAgeRating(), movie.getAgeRating());
//        Assertions.assertEquals(dto.getDurationMinutes(), movie.getDurationMinutes());
//        Assertions.assertEquals(dto.getReleaseYear(), movie.getReleaseYear());
//        Assertions.assertEquals(dto.getCinemaId(), movie.getCinema().getId());
//
//        List<Genre> genres = movie.getGenres();
//        Assertions.assertEquals(2, genres.size());
//        Assertions.assertEquals(dto.getGenreIds().get(0), genres.get(0).getId());
//        Assertions.assertEquals(dto.getGenreIds().get(1), genres.get(1).getId());
//    }
//}

