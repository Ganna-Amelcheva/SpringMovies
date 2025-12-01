package com.example.service;

import com.example.model.Movie;
import com.example.repository.MovieRepositoryImp;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class MovieServiceImp implements MovieService {
    MovieRepositoryImp movieRepositoryImp = new MovieRepositoryImp();

    @Override
    public void addMovie(Movie movie) {
        movieRepositoryImp.save(movie);
    }

    @Override
    public HashMap<Long, Movie> getAllMovies() {
        return movieRepositoryImp.findAll();
    }

    @Override
    public Movie getMovieById(Long id) {
        return movieRepositoryImp.findById(id);
    }

    @Override
    public void deleteMovie(Long id) {
        movieRepositoryImp.deleteById(id);
    }

    @Override
    public List<String> getMoviesByDirector(String director) {
        return movieRepositoryImp.findByDirector(director);
    }
}
