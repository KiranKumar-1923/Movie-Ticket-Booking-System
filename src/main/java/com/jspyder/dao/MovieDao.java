package com.jspyder.dao;


import com.jspyder.entity.MovieEntity;
import com.jspyder.enums.MovieStatus;

import java.util.List;


public interface MovieDao {
    void addMovie(MovieEntity movieEntity);
    List<MovieEntity> getMovieByStatus(MovieStatus status);
    MovieEntity getMovieByTitle(String title);
}
