package com.example.service;

import com.example.model.Movie;

import java.util.HashMap;
import java.util.List;

public interface MovieService {
    void addMovie(Movie movie);
    HashMap<Long, Movie> getAllMovies();
    Movie getMovieById(Long id);
    void deleteMovie(Long id);
    List<String> getMoviesByDirector(String director);
}
