package com.jspyder.service;

import com.jspyder.dto.MovieDto;
import com.jspyder.entity.MovieEntity;

import java.util.List;

public interface MovieService {
    void addmovie(MovieDto movieDto);
    MovieEntity getMovie(Long movieId);
    List<MovieEntity> getAllMovies();

}
