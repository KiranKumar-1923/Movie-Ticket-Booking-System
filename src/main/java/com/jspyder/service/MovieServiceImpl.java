package com.jspyder.service;

import com.jspyder.dto.MovieDto;
import com.jspyder.entity.MovieEntity;

import java.util.List;

public class MovieServiceImpl implements MovieService {
    private MovieServiceImpl movieDao=new MovieServiceImpl();

    @Override
    public void addmovie(MovieDto movieDto) {
        //convert MovieDTO to MovieEntity
        MovieEntity movieEntity = new MovieEntity();
        //mapping movieDto to MovieEntity
        movieEntity.setTitle(movieDto.getTitle());
        movieEntity.setCertification(movieDto.getCertification());
        movieEntity.setLanguage(movieDto.getLanguage());
        movieEntity.setDuration(movieDto.getDuration());
        movieEntity.setStatus(movieDto.getStatus());
        movieEntity.setCreatedBy(movieDto.getCreatedBy());

        movieDao.addMovie(movieEntity);
    }

    @Override
    public MovieEntity getMovie(Long movieId) {
        return null;
    }

    @Override
    public List<MovieEntity> getAllMovies() {
        return null;
    }
}
