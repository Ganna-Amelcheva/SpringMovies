package com.example.repository;

import com.example.model.Movie;
import java.util.HashMap;
import java.util.List;


public interface MovieRepository {
   void save(Movie movie);
   HashMap<Long, Movie> findAll();
   Movie findById(Long id);
   void deleteById(Long id);
   List<String> findByDirector(String director);
}


