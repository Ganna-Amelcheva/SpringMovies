package com.example.controller;


import com.example.model.Movie;
import com.example.service.MovieServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@Controller
public class MovieController {
    @Autowired
    MovieServiceImp moviesServiceImp;
    @GetMapping()
    public HashMap<Long, Movie> getAllMovies() {
       return moviesServiceImp.getAllMovies();
    }
    @PostMapping
    public void addMovie(@RequestBody Movie movie){
        moviesServiceImp.addMovie(movie);
    }
    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable Long id){
        return moviesServiceImp.getMovieById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteMovie(@PathVariable Long id){
        moviesServiceImp.deleteMovie(id);
    }
    @GetMapping("/director/{director}")
    public List<String> getMoviesByDirector(@PathVariable String director){
        return moviesServiceImp.getMoviesByDirector(director);
    }
}
